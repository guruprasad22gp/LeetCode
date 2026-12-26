package Minimum_Deletions_for_At_Most_K_Distinct_Characters;

import java.util.Arrays;

public class Solution1 {
	public int minDeletion(String s, int k) {
		int[] freq = new int[26];
		for (char ch : s.toCharArray()) {
			freq[ch - 'a']++;
		}

		Arrays.sort(freq);
		int count = 0;
		int i = 25;
		while (k > 0) {
			count += freq[i--];
			k--;
		}

		return s.length() - count;
	}

	public static void main(String[] args) {
		String s = "abc";
		int k = 2;
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.minDeletion(s, k));
	}
}