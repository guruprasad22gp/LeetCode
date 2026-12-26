package Bulb_Switcher_II;

public class Solution1 {
	public int flipLights(int n, int presses) {
		n = Math.min(n, 3);
		if (presses == 0) {
			return 1;
		} else if (presses == 1) {
			int[] arr = { 2, 3, 4 };
			return arr[n - 1];
		} else if (presses == 2) {
			int[] arr = { 2, 4, 7 };
			return arr[n - 1];
		} else {
			int[] arr = { 2, 4, 8 };
			return arr[n - 1];
		}
	}

	public static void main(String[] args) {
		int n = 1;
		int presses = 1;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.flipLights(n, presses));
	}
}