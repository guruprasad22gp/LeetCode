package Count_Fertile_Pyramids_in_a_Land;

public class Solution1 {
	public int countPyramids(int[][] grid) {
		int m = grid.length;
		int[][] original = new int[m][];
		int[][] reverse = new int[m][];
		for (int i = 0; i < m; i++) {
			original[i] = grid[i].clone();
			reverse[i] = grid[m - i - 1].clone();
		}

		return count(original) + count(reverse);
	}

	private int count(int[][] grid) {
		int m = grid.length;
		int n = grid[0].length;
		int res = 0;

		for (int i = 1; i < m; i++) {
			for (int j = 1; j < n - 1; j++) {
				if (grid[i][j] == 1 && grid[i - 1][j] > 0) {
					grid[i][j] = Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]) + 1;
					res += grid[i][j] - 1;
				}
			}
		}

		return res;
	}

	public static void main(String[] args) {
		int[][] grid = { { 0, 1, 1, 0 }, { 1, 1, 1, 1 } };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.countPyramids(grid));
	}
}
