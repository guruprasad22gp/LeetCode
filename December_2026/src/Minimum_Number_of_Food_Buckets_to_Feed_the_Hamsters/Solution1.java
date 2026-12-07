package Minimum_Number_of_Food_Buckets_to_Feed_the_Hamsters;

public class Solution1 {
	public int minimumBuckets(String hamsters) {
		int n = hamsters.length();
		int i = 0;
		int count = 0;
		while (i < n) {
			if (hamsters.charAt(i) == 'H') {
				if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
					count++;
					i += 3;
				} else if (i > 0 && hamsters.charAt(i - 1) == '.') {
					count++;
					i += 1;
				} else {
					return -1;
				}
			} else {
				i++;
			}
		}

		return count;
	}

	public static void main(String[] args) {
		String hamsters = "H..H";
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.minimumBuckets(hamsters));
	}
}