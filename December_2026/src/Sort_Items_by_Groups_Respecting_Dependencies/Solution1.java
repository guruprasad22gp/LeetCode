package Sort_Items_by_Groups_Respecting_Dependencies;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Solution1 {
	public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
		for (int i = 0; i < n; i++) {
			if (group[i] == -1) {
				group[i] = m++;
			}
		}

		List<List<Integer>> itemsGraph = new ArrayList<>();
		int[] itemsIndegree = new int[n];
		for (int i = 0; i < n; i++) {
			itemsGraph.add(new ArrayList<>());
		}

		List<List<Integer>> groupGraph = new ArrayList<>();
		int[] groupsIndegree = new int[m];
		for (int i = 0; i < m; i++) {
			groupGraph.add(new ArrayList<>());
		}

		for (int i = 0; i < n; i++) {
			for (int prev : beforeItems.get(i)) {
				itemsGraph.get(prev).add(i);
				itemsIndegree[i]++;

				if (group[prev] != group[i]) {
					groupGraph.get(group[prev]).add(group[i]);
					groupsIndegree[group[i]]++;
				}
			}
		}

		int[] itemsOrder = topoSort(itemsGraph, itemsIndegree);
		int[] groupOrder = topoSort(groupGraph, groupsIndegree);

		if (itemsOrder.length == 0 || groupOrder.length == 0) {
			return new int[] {};
		}

		List<List<Integer>> groupToItems = new ArrayList<>();
		for (int i = 0; i < m; i++) {
			groupToItems.add(new ArrayList<>());
		}
		for (int item : itemsOrder) {
			int items = group[item];
			groupToItems.get(items).add(item);
		}

		int[] res = new int[n];
		int i = 0;
		for (int groupO : groupOrder) {
			for (int v : groupToItems.get(groupO)) {
				res[i++] = v;
			}
		}

		return res;
	}

	private int[] topoSort(List<List<Integer>> adj, int[] indegree) {
		Queue<Integer> queue = new LinkedList<>();
		for (int i = 0; i < indegree.length; i++) {
			if (indegree[i] == 0) {
				queue.add(i);
			}
		}

		int[] res = new int[indegree.length];
		int i = 0;

		while (!queue.isEmpty()) {
			int temp = queue.poll();
			res[i++] = temp;

			for (int v : adj.get(temp)) {
				indegree[v]--;
				if (indegree[v] == 0) {
					queue.add(v);
				}
			}
		}

		return i == adj.size() ? res : new int[] {};
	}

	public static void main(String[] args) {
		int n = 8;
		int m = 2;
		int[] group = { -1, -1, 1, 0, 0, 1, 0, -1 };

		int[][] arr = { {}, { 6 }, { 5 }, { 6 }, { 3, 6 }, {}, {}, {} };

		List<List<Integer>> beforeItems = new ArrayList<>();
		for (int[] row : arr) {
			List<Integer> temp = new ArrayList<>();
			for (int x : row) {
				temp.add(x);
			}
			beforeItems.add(temp);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.sortItems(n, m, group, beforeItems)));
	}
}