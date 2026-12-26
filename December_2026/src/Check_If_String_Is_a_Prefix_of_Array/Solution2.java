package Check_If_String_Is_a_Prefix_of_Array;

public class Solution2 {
	public boolean isPrefixString(String s, String[] words) {
		int i = 0;
		int n = s.length();

		for (String st : words) {
			for (char ch : st.toCharArray()) {
				if (i < n && ch == s.charAt(i)) {
					i++;
				} else {
					return false;
				}
			}

			if (i == n) {
				return true;
			}

			if (i >= n) {
				return false;
			}
		}

		return false;
	}

	public static void main(String[] args) {
		String s = "iloveleetcode";
		String[] words = { "i", "love", "leetcode", "apples" };
		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.isPrefixString(s, words));
	}
}