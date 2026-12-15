package Replace_All_Digits_with_Characters;

public class Solution1 {
	public String replaceDigits(String s) {
		StringBuilder sb = new StringBuilder();
		for (char ch : s.toCharArray()) {
			if (Character.isAlphabetic(ch)) {
				sb.append(ch);
			} else {
				int num = ch - '0';
				char prev = sb.charAt(sb.length() - 1);
				sb.append((char) (prev + num));
			}
		}

		return sb.toString();
	}

	public static void main(String[] args) {
		String s = "a1c1e1";
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.replaceDigits(s));
	}
}