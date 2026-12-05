package Smallest_String_With_Swaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution1 {
	int[] parent;
	int[] rank;

	private int find(int x) {
		if (parent[x] == x) {
			return x;
		}
		return find(parent[x]);
	}

	private void union(int u, int v) {
		int parentU = find(u);
		int parentV = find(v);

		if (parentU == parentV) {
			return;
		}

		if (rank[parentU] == rank[parentV]) {
			rank[parentU]++;
			parent[parentV] = parentU;
		} else if (rank[parentU] > rank[parentV]) {
			parent[parentV] = parentU;
		} else {
			parent[parentU] = parentV;
		}
	}

	public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
		int n = s.length();
		parent = new int[n];
		for (int i = 0; i < n; i++) {
			parent[i] = i;
		}
		rank = new int[n];

		for (List<Integer> ls : pairs) {
			int u = ls.get(0);
			int v = ls.get(1);
			union(u, v);
		}

		HashMap<Integer, List<Integer>> map = new HashMap<>();
		for (int i = 0; i < n; i++) {
			int parentI = find(i);
			map.computeIfAbsent(parentI, k -> new ArrayList<>()).add(i);
		}

		StringBuilder sb = new StringBuilder(s);

		for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
			int key = entry.getKey();
			List<Integer> value = entry.getValue();

			int i = 0;
			char[] arr = new char[value.size()];
			for (int idx : value) {
				arr[i++] = sb.charAt(idx);
			}

			Arrays.sort(arr);

			i = 0;
			for (int idx : value) {
				sb.setCharAt(idx, arr[i++]);
			}
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		String s = "dcab";
		int[][] arr = { { 0, 3 }, { 1, 2 }, { 0, 2 } };

		List<List<Integer>> pairs = new ArrayList<>();
		for (int[] p : arr) {
			List<Integer> temp = new ArrayList<>();
			for (int x : p) {
				temp.add(x);
			}
			pairs.add(temp);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.smallestStringWithSwaps(s, pairs));
	}
}