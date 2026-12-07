package Reorder_Linked_List;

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
	public void reorderList(ListNode head) {
//		find the middle of LinkedList
		ListNode slow = head;
		ListNode fast = head;

		while (fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}

//		reverse the LinkedList from middle of list
		ListNode prev = null;
		ListNode curr = slow;

		while (curr != null) {
			ListNode next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}

//		actual problem begins
		ListNode rev = prev;
		curr = head;

		while (rev.next != null) {
			ListNode tempCurr = curr.next;
			curr.next = rev;

			ListNode tempRev = rev.next;
			rev.next = tempCurr;

			curr = tempCurr;
			rev = tempRev;
		}
	}

	public static void main(String[] args) {
		int[] nums = { 2, 4, 6, 8 };
		ListNode head = null;

		LinkedList ld = new LinkedList();
		for (int ele : nums) {
			head = ld.add(ele, head);
		}

		ld.print(head);

		Solution1 sol1 = new Solution1();
		sol1.reorderList(head);

		ld.print(head);
	}
}
