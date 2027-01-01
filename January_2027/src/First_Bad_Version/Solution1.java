package First_Bad_Version;

import java.util.Scanner;

class VersionControl {
	int bad; // the first bad version (set by the test)
	int calls = 0; // how many times isBadVersion was called

	boolean isBadVersion(int version) {
		calls++;
		return version >= bad;
	}
}

class Solution extends VersionControl {
	public int firstBadVersion(int n) {
		int low = 1;
		int high = n;
		int res = n;
		while (low <= high) {
			int mid = low + (high - low) / 2; // not (low + high) / 2, which can overflow for large n
			if (isBadVersion(mid)) {
				res = mid;
				high = mid - 1;
			} else {
				low = mid + 1;
			}
		}
		return res;
	}
}

public class Solution1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("n = ");
		int n = sc.nextInt();
		System.out.print("first bad version = ");
		int bad = sc.nextInt();

		Solution sol = new Solution();
		sol.bad = bad;
		System.out.println("Output: " + sol.firstBadVersion(n) + "  (isBadVersion called " + sol.calls + " times)");
		sc.close();
	}
}