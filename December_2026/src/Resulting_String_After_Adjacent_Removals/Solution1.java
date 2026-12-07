package Resulting_String_After_Adjacent_Removals;

import java.util.Stack;

public class Solution1 {
	public String resultingString(String s) {
		Stack<Character> stack = new Stack<>();
		for (char ch : s.toCharArray()) {
			int diff = 0;
			if (!stack.isEmpty()) {
				diff = Math.abs(ch - stack.peek());
			}

			if (diff == 1 || diff == 25) {
				stack.pop();
			} else {
				stack.add(ch);
			}
		}

		StringBuilder res = new StringBuilder();
		while (!stack.isEmpty()) {
			res.append(stack.pop());
		}

		return res.reverse().toString();
	}

	public static void main(String[] args) {
		String s = "abc";
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.resultingString(s));
	}
}