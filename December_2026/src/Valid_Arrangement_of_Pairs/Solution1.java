package Valid_Arrangement_of_Pairs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class Solution1 {
	public int[][] validArrangement(int[][] pairs) {
		int n = pairs.length;
//		 create adjacency list
//		indegree and outdegree for each node
		HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
		HashMap<Integer, Integer> inDegree = new HashMap<>();
		HashMap<Integer, Integer> outDegree = new HashMap<>();
		for (int[] x : pairs) {
			int u = x[0];
			int v = x[1];

			inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
			outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
			map.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
		}

//		calculate startnode
		int startNode = pairs[0][0];
		for (int node : map.keySet()) {
			int in = inDegree.containsKey(node) ? inDegree.get(node) : 0;
			int out = outDegree.containsKey(node) ? outDegree.get(node) : 0;
			if (out - in == 1) {
				startNode = node;
				break;
			}
		}

//		BFS
		int[] paths = new int[n + 1];
		Stack<Integer> stack = new Stack<>();
		stack.add(startNode);
		int i = 0;

		while (!stack.isEmpty()) {
			int currNode = stack.peek();
			ArrayList<Integer> list = map.get(currNode);
			if (list != null && !list.isEmpty()) {
				int nextNode = map.get(currNode).remove(list.size() - 1);
				stack.add(nextNode);
			} else {
				paths[i++] = currNode;
				stack.pop();
			}
		}

//		store the result in 2D array
		int j = 0;
		for (i = paths.length - 1; i > 0; i--) {
			pairs[j][0] = paths[i];
			pairs[j][1] = paths[i - 1];
			j++;
		}
		return pairs;
	}

	public static void main(String[] args) {
		int[][] pairs = { { 5, 1 }, { 4, 5 }, { 11, 9 }, { 9, 4 } };

		Solution1 sol1 = new Solution1();
		int[][] res = sol1.validArrangement(pairs);

		for (int[] x : res) {
			System.out.print(Arrays.toString(x) + " ");
		}
	}
}