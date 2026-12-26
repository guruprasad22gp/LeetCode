package Sum_of_Subarray_Ranges;

public class Solution1 {
	public long subArrayRanges(int[] nums) {
		int n = nums.length;
		long totalSum = 0;
		for (int i = 0; i < n; i++) {
			int min = nums[i];
			int max = nums[i];

			for (int j = i + 1; j < n; j++) {
				min = Math.min(nums[j], min);
				max = Math.max(nums[j], max);
				totalSum += max - min;
			}
		}

		return totalSum;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3 };

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.subArrayRanges(nums));
	}
}