package Maximum_Number_of_Items_From_Sale_II;

import java.util.Vector;

public class Solution1 {
	public int maximumSaleItems(int[][] items, int budget) {
		int n = items.length;
		int[] freq = new int[n + 1];
		int cheapestPrice = Integer.MAX_VALUE;
		for (int[] x : items) {
			int f = x[0];
			int p = x[1];
			cheapestPrice = Math.min(cheapestPrice, p);
			freq[f]++;
		}

		int[] factorSum = new int[n + 1];
		for (int f = 1; f <= n; f++) {
			for (int k = f; k <= n; k += f) {
				factorSum[f] += freq[k];
			}
		}

		Vector<int[]> units = new Vector<>();
		for (int[] x : items) {
			int f = x[0];
			int p = x[1];
			int count = factorSum[f] - 1;
			if (count > 0 && p < 2 * cheapestPrice) {
				units.add(new int[] { p, count });
			}
		}
		units.sort((a, b) -> {
			return Integer.compare(a[0], b[0]);
		});

		int total = 0;
		for (int[] x : units) {
			int price = x[0];
			int factorCount = x[1];
			int k = Math.min(factorCount, budget / price);
			budget -= (k * price);
			total += (k * 2);
		}

		return total + budget / cheapestPrice;
	}

	public static void main(String[] args) {
		int[][] items = { { 2, 8 }, { 1, 10 }, { 6, 6 }, { 4, 12 }, { 5, 20 }, { 5, 17 } };
		int budget = 35;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.maximumSaleItems(items, budget));
	}
}