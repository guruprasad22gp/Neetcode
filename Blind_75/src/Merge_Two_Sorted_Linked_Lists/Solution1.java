package Merge_Two_Sorted_Linked_Lists;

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
	public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
		ListNode head = new ListNode(0);
		ListNode temp = head;

		while (list1 != null && list2 != null) {
			if (list1.val < list2.val) {
				temp.next = new ListNode(list1.val);
				list1 = list1.next;
			} else {
				temp.next = new ListNode(list2.val);
				list2 = list2.next;
			}
			temp = temp.next;
		}

		while (list1 != null) {
			temp.next = new ListNode(list1.val);
			temp = temp.next;
			list1 = list1.next;
		}

		while (list2 != null) {
			temp.next = new ListNode(list2.val);
			temp = temp.next;
			list2 = list2.next;
		}

		return head.next;
	}

	public static void main(String[] args) {
		ListNode list1 = null;
		ListNode list2 = null;

		int[] nums1 = {};
		int num2[] = { 3, 5, 6 };
		LinkedList ld = new LinkedList();

		for (int ele : nums1) {
			list1 = ld.add(list1, ele);
		}
		ld.print(list1);

		for (int ele : num2) {
			list2 = ld.add(list2, ele);
		}
		ld.print(list2);

		Solution1 sol1 = new Solution1();
		ListNode head = sol1.mergeTwoLists(list1, list2);

		ld.print(head);
	}
}
