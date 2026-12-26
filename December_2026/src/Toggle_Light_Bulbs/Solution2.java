package Toggle_Light_Bulbs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution2 {
	public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
		List<Integer> res = new ArrayList<>();
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int ele : bulbs) {
			map.put(ele, map.getOrDefault(ele, 0) + 1);
		}

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			if (entry.getValue() % 2 == 1) {
				res.add(entry.getKey());
			}
		}

		Collections.sort(res);
		return res;
	}

	public static void main(String[] args) {
		List<Integer> bulbs = new ArrayList<>(Arrays.asList(10, 30, 20, 10));

		Solution2 sol1 = new Solution2();
		System.out.println("Output: " + sol1.toggleLightBulbs(bulbs));
	}
}