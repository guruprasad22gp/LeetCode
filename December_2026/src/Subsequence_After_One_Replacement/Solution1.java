package Subsequence_After_One_Replacement;

import java.util.Arrays;

public class Solution1 {
	public boolean canMakeSubsequence(String s, String t) {
		int m = s.length();
		int n = t.length();

		int j = 0;
		int[] prefix = new int[m];
		Arrays.fill(prefix, Integer.MAX_VALUE);
		for (int i = 0; i < m; i++) {
			while (j < n && s.charAt(i) != t.charAt(j)) {
				j++;
			}

			if (j == n) {
				break;
			}

			prefix[i] = j + 1;
			j++;
		}

		int[] suffix = new int[m];
		Arrays.fill(suffix, Integer.MIN_VALUE);
		j = n - 1;

		for (int i = m - 1; i >= 0; i--) {
			while (j >= 0 && s.charAt(i) != t.charAt(j)) {
				j--;
			}

			if (j < 0) {
				break;
			}

			suffix[i] = j - 1;
			j--;
		}

		for (int i = 0; i < m; i++) {
			int left = i > 0 ? prefix[i - 1] : 0;
			int right = i + 1 < m ? suffix[i + 1] : n - 1;

			if (left <= right) {
				return true;
			}
		}

		return false;
	}

	public static void main(String[] args) {
		String s = "zz";
		String t = "zyayb";
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.canMakeSubsequence(s, t));
	}
}