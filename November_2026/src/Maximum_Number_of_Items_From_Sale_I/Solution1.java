package Maximum_Number_of_Items_From_Sale_I;

public class Solution1 {
	int cheapestPrice;
	int copies[];

	public int maximumSaleItems(int[][] items, int budget) {
		int n = items.length;
		cheapestPrice = Integer.MAX_VALUE;
		copies = new int[n];
		for (int i = 0; i < n; i++) {
			int copy = 0;
			for (int j = 0; j < n; j++) {
				if (i == j) {
					continue;
				}
				if (items[j][0] % items[i][0] == 0) {
					copy++;
				}
			}
			copies[i] = copy;
			cheapestPrice = Math.min(cheapestPrice, items[i][1]);
		}
		return solve(n, items, budget);
	}

	private int solve(int n, int items[][], int budget) {
		if (n == 0) {
			return budget / cheapestPrice;
		}

		int take = 0;
		int price = items[n - 1][1];
		if (price <= budget) {
			take = 1 + copies[n - 1] + solve(n - 1, items, budget - price);
		}

		int skip = solve(n - 1, items, budget);
		return Math.max(skip, take);
	}

	public static void main(String[] args) {
		int[][] items = { { 2, 4 }, { 3, 2 }, { 4, 1 }, { 6, 4 }, { 12, 4 } };
		int budget = 8;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.maximumSaleItems(items, budget));
	}
}