package Maximum_Profit_from_Valid_Topological_Order_in_DAG;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Solution2 {
	int[] dp;

	public int maxProfit(int n, int[][] edges, int[] score) {
		HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
		int[] inDegree = new int[n];
		for (int[] x : edges) {
			int u = x[0];
			int v = x[1];
			map.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
			inDegree[v]++;
		}

		dp = new int[1 << n];
		Arrays.fill(dp, -1);
		return solve(0, map, inDegree, score, n);
	}

	private int solve(int mask, HashMap<Integer, ArrayList<Integer>> map, int[] inDegree, int[] score, int n) {
		if (mask == (1 << n) - 1) {
			return 0;
		}

		if (dp[mask] != -1) {
			return dp[mask];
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

			ArrayList<Integer> ls = map.getOrDefault(i, new ArrayList<>());
			for (int v : ls) {
				inDegree[v]--;
			}

			res = Math.max(res, pos * score[i] + solve(mask | (1 << i), map, inDegree, score, n));

			for (int v : ls) {
				inDegree[v]++;
			}
		}

		return dp[mask] = res;
	}

	public static void main(String[] args) {
		int n = 3;
		int[][] edges = { { 0, 1 }, { 0, 2 } };
		int score[] = { 1, 6, 3 };

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.maxProfit(n, edges, score));
	}
}