package Apply_Discount_Every_n_Orders;

import java.util.HashMap;

class Cashier {
	int k;
	int n;
	int discount;
	HashMap<Integer, Integer> map;

	public Cashier(int n, int discount, int[] products, int[] prices) {
		k = 0;
		this.n = n;
		this.discount = discount;
		map = new HashMap<>();
		for (int i = 0; i < products.length; i++) {
			map.put(products[i], prices[i]);
		}
	}

	public double getBill(int[] product, int[] amount) {
		double total = 0;
		k++;

		for (int i = 0; i < product.length; i++) {
			int qnt = amount[i];
			int id = product[i];

			total += qnt * map.get(id);
		}

		if (k % n == 0) {
			total = (total * (100 - discount) / 100);
		}

		return total;
	}
}

public class Solution1 {
	public static void main(String[] args) {
		Cashier cash = new Cashier(3, 50, new int[] { 1, 2, 3, 4, 5, 6, 7 },
				new int[] { 100, 200, 300, 400, 300, 200, 100 });

		System.out.println("Output: " + cash.getBill(new int[] { 1, 2 }, new int[] { 1, 2 }));
		System.out.println("Output: " + cash.getBill(new int[] { 3, 7 }, new int[] { 10, 10 }));
		System.out.println(
				"Output: " + cash.getBill(new int[] { 1, 2, 3, 4, 5, 6, 7 }, new int[] { 1, 1, 1, 1, 1, 1, 1 }));
		System.out.println("Output: " + cash.getBill(new int[] { 4 }, new int[] { 10 }));
		System.out.println("Output: " + cash.getBill(new int[] { 7, 3 }, new int[] { 10, 10 }));
		System.out.println(
				"Output: " + cash.getBill(new int[] { 7, 5, 3, 1, 6, 4, 2 }, new int[] { 10, 10, 10, 9, 9, 9, 7 }));
		System.out.println("Output: " + cash.getBill(new int[] { 2, 3, 5 }, new int[] { 5, 3, 2 }));

	}
}
