package Longest_Non_Decreasing_Subarray_After_Replacing_at_Most_One_Element;

public class Solution1 {
	public int longestSubarray(int[] nums) {
		int n = nums.length;
		int i = 0;
		int prev = 0;
		int res = 1;

		while (i < n) {
			int j = i;
			while (j + 1 < n && nums[j] <= nums[j + 1]) {
				j++;
			}
			int len = j - i + 1;
			res = Math.max(res, Math.min(len + 1, n));

			boolean changeLeft = i - 2 >= 0 && nums[i - 2] <= nums[i];
			boolean changeCurr = i - 1 >= 0 && i + 1 < n && nums[i - 1] <= nums[i + 1];
			if (changeCurr || changeLeft) {
				res = Math.max(res, prev + len);
			}
			prev = len;
			i = j + 1;
		}

		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 1, 2 };

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.longestSubarray(nums));
	}
}