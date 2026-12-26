package Toggle_Light_Bulbs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Solution1 {
	public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
		Collections.sort(bulbs);
		int i = 0;
		int n = bulbs.size();
		List<Integer> res = new ArrayList<>();
		while (i < n) {
			int bulb = bulbs.get(i);
			int count = 0;
			while (i < n && bulb == bulbs.get(i)) {
				count++;
				i++;
			}
			if (count % 2 == 1) {
				res.add(bulb);
			}
		}

		Collections.sort(res);
		return res;
	}

	public static void main(String[] args) {
		List<Integer> bulbs = new ArrayList<>(Arrays.asList(10, 30, 20, 10));

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.toggleLightBulbs(bulbs));
	}
}