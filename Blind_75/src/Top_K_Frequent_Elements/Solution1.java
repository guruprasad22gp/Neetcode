package Top_K_Frequent_Elements;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Node {
	int ele;
	int freq;

	Node(int ele, int freq) {
		this.ele = ele;
		this.freq = freq;
	}
}

public class Solution1 {
	public int[] topKFrequent(int[] nums, int k) {
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int ele : nums) {
			map.put(ele, map.getOrDefault(ele, 0) + 1);
		}

		Node[] arr = new Node[map.size()];
		int i = 0;
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			arr[i++] = new Node(entry.getKey(), entry.getValue());
		}

		Arrays.sort(arr, (a, b) -> {
			return Integer.compare(b.freq, a.freq);
		});

		int res[] = new int[k];
		for (i = 0; i < k; i++) {
			res[i] = arr[i].ele;
		}

		return res;
	}

	public static void main(String[] args) {
		int[] nums = { 1, 2, 2, 3, 3, 3 };
		int k = 2;

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + Arrays.toString(sol1.topKFrequent(nums, k)));
	}
}