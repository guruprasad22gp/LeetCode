package Sum_of_Subarray_Ranges;

import java.util.Stack;

public class Solution2 {
	int n;

	private int[] nextSmallerElementLeft(int[] arr) {
		int[] left = new int[n];
		Stack<Integer> stack = new Stack<>();
		for (int i = 0; i < n; i++) {
			if (stack.isEmpty()) {
				left[i] = -1;
			} else {
				while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
					stack.pop();
				}
				left[i] = stack.isEmpty() ? -1 : stack.peek();
			}

			stack.add(i);
		}

		return left;
	}

	private int[] nextSmallerElementRight(int[] arr) {
		int[] right = new int[n];
		Stack<Integer> stack = new Stack<>();
		for (int i = n - 1; i >= 0; i--) {
			if (stack.isEmpty()) {
				right[i] = n;
			} else {
				while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
					stack.pop();
				}

				right[i] = stack.isEmpty() ? n : stack.peek();
			}
			stack.add(i);
		}

		return right;
	}

	public long subArrayRanges(int[] nums) {
		n = nums.length;
		int[] NSL = nextSmallerElementLeft(nums);
		int[] NSR = nextSmallerElementRight(nums);
		long totalSumMin = 0;
		int[] NGL = nextGreaterElementLeft(nums);
		int[] NGR = nextGreaterElementRight(nums);
		long totalSumMax = 0;
		for (int i = 0; i < n; i++) {
			long left1 = i - NSL[i];
			long right1 = NSR[i] - i;
			totalSumMin += left1 * right1 * nums[i];

			long left2 = i - NGL[i];
			long right2 = NGR[i] - i;
			totalSumMax += left2 * right2 * nums[i];
		}

		return totalSumMax - totalSumMin;
	}

	private int[] nextGreaterElementLeft(int[] arr) {
		int[] left = new int[n];
		Stack<Integer> stack = new Stack<>();
		for (int i = 0; i < n; i++) {
			if (stack.isEmpty()) {
				left[i] = -1;
			} else {
				while (!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
					stack.pop();
				}

				left[i] = stack.isEmpty() ? -1 : stack.peek();
			}

			stack.add(i);
		}

		return left;
	}

	private int[] nextGreaterElementRight(int[] arr) {
		int[] right = new int[n];
		Stack<Integer> stack = new Stack<>();
		for (int i = n - 1; i >= 0; i--) {
			if (stack.isEmpty()) {
				right[i] = n;
			} else {
				while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
					stack.pop();
				}
				right[i] = stack.isEmpty() ? n : stack.peek();
			}

			stack.add(i);
		}

		return right;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3 };

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.subArrayRanges(nums));
	}
}