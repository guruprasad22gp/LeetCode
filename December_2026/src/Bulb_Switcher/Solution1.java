package Bulb_Switcher;

public class Solution1 {
	public int bulbSwitch(int n) {
		return (int) Math.sqrt(n);
	}

	public static void main(String[] args) {
		int n = 100;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.bulbSwitch(n));
	}
}
