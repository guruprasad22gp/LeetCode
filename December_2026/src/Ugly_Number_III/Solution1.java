package Ugly_Number_III;

public class Solution1 {
	public int nthUglyNumber(int n, int a, int b, int c) {
		long num = 1;

		while (n > 0) {
			if (num % a == 0 || num % b == 0 || num % c == 0) {
				n--;

				if (n == 0) {
					break;
				}
			}
			num++;
		}

		return (int) num;
	}

	public static void main(String[] args) {
		int n = 1000000000;
		int a = 217983653;
		int b = 2;
		int c = 336916467;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.nthUglyNumber(n, a, b, c));
	}
}