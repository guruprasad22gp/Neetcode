package Reverse_Linked_List;

class ListNode {
	int val;
	ListNode next;

	ListNode(int val) {
		this.val = val;
		this.next = null;
	}
}

class LinkedList {
	ListNode add(ListNode head, int val) {
		if (head == null) {
			head = new ListNode(val);
			return head;
		}

		ListNode temp = head;

		while (temp.next != null) {
			temp = temp.next;
		}

		temp.next = new ListNode(val);
		return head;
	}

	void print(ListNode head) {
		System.out.print("Output: ");
		while (head != null) {
			System.out.print(head.val + " ");
			head = head.next;
		}
		System.out.println();
	}
}

public class Solution1 {
	public ListNode reverseList(ListNode head) {
		ListNode prev = null;
		ListNode curr = head;

		while (curr != null) {
			ListNode next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}

		return prev;
	}

	public static void main(String[] args) {
		int[] nums = { 0 };

		ListNode head = null;
		LinkedList list = new LinkedList();
		for (int ele : nums) {
			head = list.add(head, ele);
		}

		list.print(head);

		Solution1 sol1 = new Solution1();
		head = sol1.reverseList(head);
		list.print(head);
	}
}