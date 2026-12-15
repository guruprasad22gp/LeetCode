package Find_All_Groups_of_Farmland;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution1 {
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
					DFS(i, j, land);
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

	private void DFS(int i, int j, int[][] land) {
		land[i][j] = 0;
		r = Math.max(r, i);
		c = Math.max(c, j);

		for (int[] x : directions) {
			int p = x[0] + i;
			int q = x[1] + j;

			if (p >= 0 && q >= 0 && p < m && q < n && land[p][q] == 1) {
				DFS(p, q, land);
			}
		}
	}

	public static void main(String[] args) {
		int[][] land = { { 1, 1 }, { 1, 1 } };
		Solution1 sol1 = new Solution1();
		land = sol1.findFarmland(land);
		for (int[] x : land) {
			System.out.println(Arrays.toString(x));
		}
	}
}