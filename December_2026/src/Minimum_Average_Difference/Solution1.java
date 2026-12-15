package Minimum_Average_Difference;

public class Solution1 {
	public int minimumAverageDifference(int[] nums) {
		int n = nums.length;
		long[] prefixSum = new long[n];
		prefixSum[0] = nums[0];
		for (int i = 1; i < n; i++) {
			prefixSum[i] = prefixSum[i - 1] + nums[i];
		}

		long minValue = Long.MAX_VALUE;
		int res = -1;

		for (int i = 0; i < n; i++) {
			long leftSum = prefixSum[i];
			long leftAvg = leftSum / (i + 1);
			long rightSum = prefixSum[n - 1] - prefixSum[i];
			long rightAvg = n - i - 1 == 0 ? 0 : rightSum / (n - i - 1);
			long value = Math.abs(rightAvg - leftAvg);

			if (value < minValue) {
				minValue = value;
				res = i;
			}
		}

		return res;
	}

//	i = 0; leftSum = 2, rightSUm = 25 diff = 2 - 5 = 3;
//	i = 1: leftSum = 7, rightSum = 20 diff = 3 - 5 = 2;
//	i = 2 leftSum = 10, rightSum = 17 diff = 3 - 5 = 2;
//	i = 3 leftSum = 19, rightSUm = 8, diff = 4 - 4 = 0;
//	i = 4 leftSum = 24, rightSum = 3, diff = 4 - 3 = 1;
//	i = 5 leftSum = 27, rightSum = 0, diff = 4 - 0 = 4

	public static void main(String[] args) {
		int[] nums = { 2, 5, 3, 9, 5, 3 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.minimumAverageDifference(nums));
	}
}