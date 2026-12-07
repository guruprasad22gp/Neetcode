package Reverse_Linked_List;

public class Solution2 {
	public ListNode reverseList(ListNode head) {
		return solve(head);
	}

	private ListNode solve(ListNode head) {
		if (head == null || head.next == null) {
			return head;
		}

		ListNode last = solve(head.next);
		head.next.next = head;
		head.next = null;
		return last;
	}

	public static void main(String[] args) {
		int[] nums = { 0, 2, 3, 5, 6 };

		ListNode head = null;
		LinkedList list = new LinkedList();
		for (int ele : nums) {
			head = list.add(head, ele);
		}

		list.print(head);

		Solution2 sol1 = new Solution2();
		head = sol1.reverseList(head);
		list.print(head);
	}
}
