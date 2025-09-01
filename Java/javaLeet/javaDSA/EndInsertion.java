public class EndInsertion {
    private ListNode head;
    
    public class ListNode{
        private int data;
        private ListNode next;
    
        public ListNode(int data){
            this.data=data;
            this.next=null;
        }
    }
    public void display(){
        ListNode Current=head;
        while(Current!=null){
            System.out.print(Current.data+" --> ");
            Current =Current.next;
        }
        System.out.println("null");
    }
    public void insertLast(int value){
        ListNode newnode1=new ListNode(value);
        if(head==null){
            head=newnode1;
            return;
        }
        ListNode Current = head;
        while(null!=Current.next){
            Current=Current.next;
        }
        Current.next=newnode1;
    }
    public static void main(String[] args) {
        EndInsertion si= new EndInsertion();
        si.display();
        System.out.println("After incertion:");
        si.insertLast(10);
        si.insertLast(20);
        si.insertLast(30);
        si.display();
        }
}
