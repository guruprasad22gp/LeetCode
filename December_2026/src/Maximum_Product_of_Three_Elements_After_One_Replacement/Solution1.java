package Maximum_Product_of_Three_Elements_After_One_Replacement;

public class Solution1 {
	public long maxProduct(int[] nums) {
		int first = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;

		for (int ele : nums) {
			if (Math.abs(ele) > first) {
				second = first;
				first = Math.abs(ele);
			} else if (Math.abs(ele) > second) {
				second = Math.abs(ele);
			}
		}

		return 100000L * first * second;
	}

	public static void main(String[] args) {
		int[] nums = { -5, 7, 0 };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.maxProduct(nums));
	}
}