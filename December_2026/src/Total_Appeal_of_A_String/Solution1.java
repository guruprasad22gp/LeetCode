package Total_Appeal_of_A_String;

import java.util.HashSet;

public class Solution1 {
	public long appealSum(String s) {
		int n = s.length();
		long result = 0;
		for (int i = 0; i < n; i++) {
			HashSet<Character> set = new HashSet<>();
			for (int j = i; j < n; j++) {
				set.add(s.charAt(j));
				result += set.size();
			}
		}

		return result;
	}

	public static void main(String[] args) {
		String s = "abbca";
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.appealSum(s));
	}
}