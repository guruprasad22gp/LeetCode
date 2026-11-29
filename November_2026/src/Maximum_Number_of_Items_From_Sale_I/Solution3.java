package Maximum_Number_of_Items_From_Sale_I;

public class Solution3 {
	public int maximumSaleItems(int[][] items, int budget) {
		int n = items.length;
		int copies[] = new int[n];
		int cheapestPrice = Integer.MAX_VALUE;
		for (int i = 0; i < n; i++) {
			int copy = 0;
			cheapestPrice = Math.min(cheapestPrice, items[i][1]);
			for (int j = 0; j < n; j++) {
				if (i == j) {
					continue;
				}

				if (items[j][0] % items[i][0] == 0) {
					copy++;
				}
			}
			copies[i] = copy;
		}

		int[][] dp = new int[n + 1][budget + 1];
		for (int i = 0; i <= budget; i++) {
			dp[0][i] = i / cheapestPrice;
		}

		for (int i = 1; i <= n; i++) {
			for (int j = 0; j <= budget; j++) {
				int skip = dp[i - 1][j];
				int take = 0;
				if (items[i - 1][1] <= j) {
					take = 1 + copies[i - 1] + dp[i - 1][j - items[i - 1][1]];
				}
				dp[i][j] = Math.max(take, skip);
			}
		}

		return dp[n][budget];
	}

	public static void main(String[] args) {
		int[][] items = { { 2, 4 }, { 3, 2 }, { 4, 1 }, { 6, 4 }, { 12, 4 } };
		int budget = 8;
		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.maximumSaleItems(items, budget));
	}
}