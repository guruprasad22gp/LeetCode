package Maximum_Profit_from_Valid_Topological_Order_in_DAG;

import java.util.ArrayList;

public class Solution1 {
	public int maxProfit(int n, int[][] edges, int[] score) {
		ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			adj.add(new ArrayList<>());
		}
		int[] inDegree = new int[n];
		for (int[] x : edges) {
			int u = x[0];
			int v = x[1];
			adj.get(u).add(v);
			inDegree[v]++;
		}

		return solve(0, adj, score, inDegree, n);
	}

	private int solve(int mask, ArrayList<ArrayList<Integer>> adj, int[] score, int[] inDegree, int n) {
		if (mask == (1 << n) - 1) {
			return 0;
		}

		int pos = Integer.bitCount(mask) + 1;
		int res = 0;
		for (int i = 0; i < n; i++) {
			if ((mask & (1 << i)) != 0) {
				continue;
			}

			if (inDegree[i] != 0) {
				continue;
			}

			for (int v : adj.get(i)) {
				inDegree[v]--;
			}

			res = Math.max(res, pos * score[i] + solve(mask | (1 << i), adj, score, inDegree, n));

			for (int v : adj.get(i)) {
				inDegree[v]++;
			}
		}

		return res;
	}

	public static void main(String[] args) {
		int n = 3;
		int[][] edges = { { 0, 1 }, { 0, 2 } };
		int score[] = { 1, 6, 3 };

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.maxProfit(n, edges, score));
	}
}