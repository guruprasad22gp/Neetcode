package Reorder_Linked_List;

import java.util.Stack;

public class Solution2 {
	public void reorderList(ListNode head) {
		Stack<ListNode> stack = new Stack<>();
		ListNode curr = head;

		while (curr != null) {
			stack.add(curr);
			curr = curr.next;
		}

		int k = stack.size() / 2;

		curr = head;
		while (k > 0) {
			ListNode topNode = stack.pop();
			ListNode temp = curr.next;
			curr.next = topNode;
			topNode.next = temp;
			curr = temp;
			k--;
		}
		curr.next = null;
	}

	public static void main(String[] args) {
		int[] nums = { 2, 4, 6, 8 };
		ListNode head = null;

		LinkedList ld = new LinkedList();
		for (int ele : nums) {
			head = ld.add(ele, head);
		}

		ld.print(head);

		Solution2 sol1 = new Solution2();
		sol1.reorderList(head);

		ld.print(head);
	}
}
