package Check_if_an_Original_String_Exists_Given_Two_Encoded_Strings;

public class Solution1 {
	int m;
	int n;

	public boolean possiblyEquals(String s1, String s2) {
		m = s1.length();
		n = s2.length();
		return solve(0, 0, 0, s1, s2);
	}

	private boolean solve(int i, int j, int diff, String s1, String s2) {
		if (i == m && j == n) {
			return diff == 0;
		}

		if (i < m && Character.isDigit(s1.charAt(i))) {
			int num = 0;
			for (int k = i; k < m && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
				num = num * 10 + s1.charAt(k) - '0';
				if (solve(k + 1, j, diff + num, s1, s2)) {
					return true;
				}
			}
		}

		if (j < n && Character.isDigit(s2.charAt(j))) {
			int num = 0;
			for (int k = j; k < n && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
				num = num * 10 + s2.charAt(k) - '0';
				if (solve(i, k + 1, diff - num, s1, s2)) {
					return true;
				}
			}
		}

		if (j < n && diff > 0 && Character.isLetter(s2.charAt(j))) {
			if (solve(i, j + 1, diff - 1, s1, s2)) {
				return true;
			}
		}

		if (i < m && diff < 0 && Character.isLetter(s1.charAt(i))) {
			if (solve(i + 1, j, diff + 1, s1, s2)) {
				return true;
			}
		}

		if (i < m && j < n && diff == 0 && s1.charAt(i) == s2.charAt(j)) {
			if (solve(i + 1, j + 1, diff, s1, s2)) {
				return true;
			}
		}

		return false;
	}

	public static void main(String[] args) {
		String s1 = "internationalization";
		String s2 = "i18n";

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.possiblyEquals(s1, s2));
	}
}