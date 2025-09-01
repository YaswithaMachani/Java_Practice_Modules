public class SingleLinkedList {
    private ListNode head;

    private static class ListNode{
        private int data;
        private ListNode next;

        public ListNode(int data){
            this.data=data;
            this.next=null;
        }
    } 
    public void display(){
        ListNode Current = head;
        while(Current!=null){
            System.out.print(Current.data+"--> ");
            Current=Current.next;
        }
        System.out.print("null");
    }
    public int length(){
        if(head==null){
            return 0;
        }
        int count=0;
        ListNode Current=head;
        while(Current!=null){
            count++;
            Current = Current.next;
        }
        return count;
    }
    public static void main(String[] args) {
        SingleLinkedList sll = new SingleLinkedList();
        sll.head = new ListNode(10);
        ListNode second = new ListNode(20);
        ListNode third = new ListNode(30);
        ListNode fourth = new ListNode(40);
        sll.head.next=second;
        second.next=third;
        third.next=fourth;
        sll.display();
        System.out.println();
        System.out.println("length of linkedlist is "+sll.length());
    }
}
