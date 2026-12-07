package Minimum_Window_Substring;

import java.util.HashMap;

public class Solution1 {
	public String minWindow(String s, String t) {
		if (t.length() > s.length()) {
			return "";
		}
		HashMap<Character, Integer> map = new HashMap<>();
		for (char ch : t.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		int countRequired = t.length();
		int i = 0;
		int j = 0;
		int start_i = 0;
		int n = s.length();
		int minWindow = Integer.MAX_VALUE;

		while (j < n) {
			char ch = s.charAt(j);
			if (map.containsKey(ch) && map.get(ch) > 0) {
				countRequired--;
			}

			map.put(ch, map.getOrDefault(ch, 0) - 1);

			while (countRequired == 0) {
				int currWindSize = j - i + 1;
				if (minWindow > currWindSize) {
					minWindow = currWindSize;
					start_i = i;
				}

				map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);

				if (map.get(s.charAt(i)) > 0) {
					countRequired++;
				}
				i++;
			}

			j++;
		}

		return minWindow == Integer.MAX_VALUE ? "" : s.substring(start_i, start_i + minWindow);
	}

	public static void main(String[] args) {
		String s = "OUZODYXAZV", t = "XYZ";
		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.minWindow(s, t));
	}
}
