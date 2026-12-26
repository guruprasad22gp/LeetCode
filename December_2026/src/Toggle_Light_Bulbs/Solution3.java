package Toggle_Light_Bulbs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution3 {
	public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
		List<Integer> res = new ArrayList<>();
		int[] freq = new int[101];
		for (int ele : bulbs) {
			freq[ele]++;
		}
		for (int i = 0; i < 101; i++) {
			if (freq[i] % 2 == 1) {
				res.add(i);
			}
		}
		return res;
	}

	public static void main(String[] args) {
		List<Integer> bulbs = new ArrayList<>(Arrays.asList(10, 30, 20, 10));

		Solution3 sol1 = new Solution3();
		System.out.println("Output: " + sol1.toggleLightBulbs(bulbs));
	}
}