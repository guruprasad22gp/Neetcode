package Encode_and_Decode_Strings;

import java.util.ArrayList;
import java.util.List;

class Solution {
	public String encode(List<String> strs) {
		StringBuilder sb = new StringBuilder();
		for (String str : strs) {
			sb.append(str.length()).append("#").append(str);
		}

		return sb.toString();
	}

	public List<String> decode(String str) {
		List<String> res = new ArrayList<>();
		int i = 0;
		while (i < str.length()) {
			int j = i;
			while (Character.isDigit(str.charAt(j))) {
				j++;
			}

			int len = Integer.parseInt(str.substring(i, j));
			String sub = str.substring(j + 1, j + 1 + len);
			res.add(sub);

			i = j + 1 + len;
		}

		return res;
	}
}

public class Solution1 {
	public static void main(String[] args) {
		List<String> strs = new ArrayList<>();
		strs.add("Apple");
		strs.add("Ball");
		strs.add("Cat");

		Solution sol1 = new Solution();
		String s = sol1.encode(strs);
		System.out.println("Encoded String: " + s);
		List<String> res = sol1.decode(s);
		System.out.println("Decoded String: " + res);
	}
}