package Match_Substring_After_Replacement;

import java.util.HashMap;
import java.util.HashSet;

public class Solution1 {
	public boolean matchReplacement(String s, String sub, char[][] mappings) {
		int subLen = sub.length();
		HashMap<Character, HashSet<Character>> map = new HashMap<>();
		for (char[] x : mappings) {
			map.computeIfAbsent(x[0], k -> new HashSet<>()).add(x[1]);
		}

		int n = s.length();

		for (int i = 0; i <= n - subLen; i++) {
			boolean found = true;

			for (int j = 0; j < subLen; j++) {
				char ch = s.charAt(i + j);
				char subCh = sub.charAt(j);
				if (ch == subCh) {
					continue;
				} else {

					if (!map.containsKey(subCh)) {
						found = false;
						break;
					}

					if (!map.get(subCh).contains(ch)) {
						found = false;
						break;
					}
				}
			}

			if (found) {
				return true;
			}
		}

		return false;
	}

	public static void main(String[] args) {
		String s = "fool3e7bar";
		String sub = "leet";
		char[][] mappings = { { 'e', '3' }, { 't', '7' }, { 't', '8' } };
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.matchReplacement(s, sub, mappings));
	}
}