package Longest_Arithmetic_Sequence_After_Changing_At_Most_One_Element;

public class Solution1 {
	public int longestArithmetic(int[] nums) {
		int n = nums.length;
		int i = 2;
		int len = 2;
		int res = 0;

		while (i < n) {
			if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
				len++;
			} else {
				len = 2;
			}
			res = Math.max(res, Math.min(len + 1, n));
			i++;
		}

		for (i = 1; i < n - 1; i++) {
			int gap = nums[i + 1] - nums[i - 1];
			if (gap % 2 != 0) {
				continue;
			}

			int d = gap / 2;
			if (nums[i] - nums[i - 1] == d) {
				continue;
			}

			int left = 1;
			for (int j = i - 1; j > 0 && nums[j] - nums[j - 1] == d; j--) {
				left++;
			}

			int right = 1;
			for (int j = i + 1; j + 1 < n && nums[j + 1] - nums[j] == d; j++) {
				right++;
			}
			res = Math.max(res, left + right + 1);
		}
		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 2, 2, 1, 1 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.longestArithmetic(nums));
	}
}