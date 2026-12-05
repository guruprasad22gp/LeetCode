package First_Matching_Character_From_Both_Ends;

public class Solution1 {
	public int firstMatchingIndex(String s) {
		int i = 0;
		int j = s.length() - 1;

		while (i <= j) {
			if (s.charAt(i) == s.charAt(j)) {
				return i;
			}

			i++;
			j--;
		}

		return -1;
	}

	public static void main(String[] args) {
		String s = "abcacbd";
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.firstMatchingIndex(s));
	}
}