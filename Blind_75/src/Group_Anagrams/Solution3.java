package Group_Anagrams;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Solution3 {
	int[] primes = { 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97,
			101 };

	public List<List<String>> groupAnagrams(String[] strs) {
		HashMap<Long, List<String>> map = new HashMap<>();
		for (String s : strs) {
			long num = 1;
			for (char ch : s.toCharArray()) {
				num *= primes[ch - 'a'];
			}

			map.computeIfAbsent(num, k -> new ArrayList<>()).add(s);
		}

		return new ArrayList<>(map.values());
	}

	public static void main(String[] args) {
		String[] strs = { "act", "pots", "tops", "cat", "stop", "hat" };
		Solution3 sol1 = new Solution3();
		List<List<String>> res = sol1.groupAnagrams(strs);
		for (List<String> ls : res) {
			System.out.println(ls);
		}
	}
}
