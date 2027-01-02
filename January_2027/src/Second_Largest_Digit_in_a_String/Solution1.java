package Second_Largest_Digit_in_a_String;

public class Solution1 {
	public int secondHighest(String s) {
		int first = -1;
		int second = -1;
		for (char ch : s.toCharArray()) {
			if (!Character.isDigit(ch)) {
				continue;
			}

			int num = ch - '0';
			if (num > first) {
				second = first;
				first = num;
			} else if (first != num && num > second) {
				second = num;
			}
		}

		return second;
	}

	public static void main(String[] args) {
		String s = "dfa12321afd";
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.secondHighest(s));
	}
}
