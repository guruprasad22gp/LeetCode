package Replace_Elements_in_an_Array;

import java.util.Arrays;
import java.util.HashMap;

public class Solution1 {
	public int[] arrayChange(int[] nums, int[][] operations) {
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < nums.length; i++) {
			map.put(nums[i], i);
		}

		for (int[] x : operations) {
			int num = x[0];
			int idx = map.get(num);
			nums[idx] = x[1];
			map.put(x[1], idx);
		}
		return nums;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 4, 6 };
		int[][] operations = { { 1, 3 }, { 4, 7 }, { 6, 1 } };
		System.out.println("Output: " + Arrays.toString(nums));
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.arrayChange(nums, operations)));
	}
}