package Find_All_Groups_of_Farmland;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Solution2 {
	int m;
	int n;
	int r;
	int c;
	int[][] directions = { { 0, -1 }, { 1, 0 }, { 0, 1 }, { -1, 0 } };

	public int[][] findFarmland(int[][] land) {
		m = land.length;
		n = land[0].length;
		List<List<Integer>> arr = new ArrayList<>();
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				if (land[i][j] == 1) {
					List<Integer> ans = new ArrayList<>();
					ans.add(i);
					ans.add(j);
					r = -1;
					c = -1;
					BFS(i, j, land);
					ans.add(r);
					ans.add(c);
					arr.add(ans);
				}
			}
		}

		int[][] res = new int[arr.size()][4];
		for (int k = 0; k < arr.size(); k++) {
			int j = 0;
			for (int ele : arr.get(k)) {
				res[k][j++] = ele;
			}
		}

		return res;
	}

	private void BFS(int i, int j, int[][] land) {
		Queue<int[]> queue = new LinkedList<>();
		queue.add(new int[] { i, j });
		r = i;
		c = j;

		land[i][j] = 0;

		while (!queue.isEmpty()) {
			int[] temp = queue.poll();
			int u = temp[0];
			int v = temp[1];

			for (int[] x : directions) {
				int p = x[0] + u;
				int q = x[1] + v;

				if (p >= 0 && q >= 0 && p < m && q < n && land[p][q] == 1) {
					r = Math.max(p, r);
					c = Math.max(q, c);
					land[p][q] = 0;
					queue.add(new int[] { p, q });
				}
			}
		}
	}

	public static void main(String[] args) {
		int[][] land = { { 1, 1 }, { 1, 1 } };
		Solution2 sol1 = new Solution2();
		land = sol1.findFarmland(land);
		for (int[] x : land) {
			System.out.println(Arrays.toString(x));
		}
	}
}