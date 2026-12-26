package Check_If_String_Is_a_Prefix_of_Array;

public class Solution1 {
	public boolean isPrefixString(String s, String[] words) {
		String str = "";
		for (String st : words) {
			str += st;
			if (str.equals(s)) {
				return true;
			}

			if (str.length() >= s.length()) {
				return false;
			}
		}

		return false;
	}

	public static void main(String[] args) {
		String s = "iloveleetcode";
		String[] words = { "i", "love", "leetcode", "apples" };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isPrefixString(s, words));
	}
}