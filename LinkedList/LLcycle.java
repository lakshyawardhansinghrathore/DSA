public class LLcycle {
    public DeleteMiddleLinkedList detectCycle(DeleteMiddleLinkedList head) {
        if(head == null || head.next == null){
            return null;
        }
        DeleteMiddleLinkedList slow = head;
        DeleteMiddleLinkedList fast = head;

        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;

            if(fast == slow){
                DeleteMiddleLinkedList ptr1 = head;
                DeleteMiddleLinkedList ptr2 = slow;

                while (ptr1 != ptr2) {
                    ptr1 = ptr1.next;
                    ptr2 = ptr2.next;
                }
                return ptr1;
                }
            
        }

        return null;
    }
}