package Valid_Anagram;

import java.util.HashMap;

public class Solution1 {
	public boolean isAnagram(String s, String t) {
		HashMap<Character, Integer> map = new HashMap<>();
		for (char ch : s.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		for (char ch : t.toCharArray()) {
			if (!map.containsKey(ch)) {
				return false;
			}

			map.put(ch, map.getOrDefault(ch, 0) - 1);
			if (map.get(ch) == 0) {
				map.remove(ch);
			}
		}

		return map.size() == 0;

	}

	public static void main(String[] args) {
		String s = "racecar";
		String t = "carrace";

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.isAnagram(s, t));
	}
}