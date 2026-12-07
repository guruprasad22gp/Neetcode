package Linked_List_Cycle_Detection;

class ListNode {
	int val;
	ListNode next;

	ListNode(int val) {
		this.val = val;
		this.next = null;
	}
}

class LinkedList {
	ListNode add(int val, ListNode head) {
		if (head == null) {
			return head = new ListNode(val);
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
	public boolean hasCycle(ListNode head) {
		ListNode first = head;
		ListNode second = head;

		while (second != null && second.next != null) {
			first = first.next;
			second = second.next.next;
			if (first == second) {
				return true;
			}
		}

		return false;
	}

	public static void main(String[] args) {
		int num[] = { 1, 2, 3, 4, 5 };

		LinkedList ld = new LinkedList();

		ListNode head = null;
		for (int ele : num) {
			head = ld.add(ele, head);
		}

		Solution1 sol1 = new Solution1();
		System.out.println("Output: " + sol1.hasCycle(head));
	}
}
