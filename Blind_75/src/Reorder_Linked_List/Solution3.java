package Reorder_Linked_List;

public class Solution3 {
	ListNode curr;

	public void reorderList(ListNode head) {
		curr = head;
		solve(head);
	}

	private void solve(ListNode head) {
		if (head == null) {
			return;
		}

		solve(head.next);
		ListNode temp = curr.next;
		if (curr.next == null) {
			return;
		}

		if (curr == head) {
			curr.next = null;
			return;
		}

		curr.next = head;
		head.next = (temp == head) ? null : temp;
		curr = temp;
	}

	public static void main(String[] args) {
		int[] nums = { 2, 4, 6, 8 };
		ListNode head = null;

		LinkedList ld = new LinkedList();
		for (int ele : nums) {
			head = ld.add(ele, head);
		}

		ld.print(head);

		Solution3 sol1 = new Solution3();
		sol1.reorderList(head);

		ld.print(head);
	}
}
