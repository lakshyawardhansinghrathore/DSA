import java.util.*;

class ListNode{
    int val;
    ListNode next;
    ListNode(){};
    ListNode(int val){this.val = val};
    ListNide(int val, ListNode next){
        this.val = val;
        this.next = next;
    }
}

class Solution{
    public int pairSum(ListNode head){
        int length = 0;
        ListNode temp = head;

        while(temp != null){
            length++;
            temp = temp.next;
        }

        int mid = length/2;
        
        ListNode midNode = head;
        for(int i= 0; i < mid; i++){
            midNode = midNode.next;
        }

        ListNode prev = null;
        ListNode curr = midNode;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        int max = Integer.MIN_VALUE;

        while(prev != null){
            int val = head.val + prev.val;

            max = Math.max(val, max);

            head = head.next;
            prev = prev.next;
        }

        return max;
    }
}

// Optimal way

class Solution2{
    public int pairSum(ListNode head){
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode prev = null;
        ListNode curr = slow;

        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        int max = 0;
        ListNode first = head;
        ListNode second = prev;

        while(second != null){
            max = Math.max(max, first.val + second.val);

            first= first.next;
            second = second.next;
        }

        return max;
    }
}