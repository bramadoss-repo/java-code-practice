public class AddTwoNumberNodes {


    public ListNode addTwoNumber(ListNode l1 , ListNode l2)
    {
        ListNode tempNode = new ListNode(0);
        ListNode currentNode = tempNode;

        int carry = 0;
        while(l1 != null && l2 !=null && carry !=0)
        {
            int tempVal = carry + (l1 != null? l1.val:0) + (l2 != null?l2.val:0);
            carry = tempVal/10;
            currentNode.next = new ListNode(tempVal%10);
            currentNode = currentNode.next;
            if(l1 !=null)
            {
                l1 = l1.next;
            }
            if(l2 != null)
            {
                l2 = l2.next;
            }

        }
       return tempNode.next;
    }

}

