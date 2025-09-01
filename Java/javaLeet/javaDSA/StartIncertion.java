public class StartIncertion {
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
    public void insert(int value){
        ListNode newnode1=new ListNode(value);
        newnode1.next=head;
        head=newnode1;
    }
    public static void main(String[] args){
        StartIncertion si= new StartIncertion();
        si.display();
        System.out.println("After incertion:");
        si.insert(20);
        si.display();
    }
}
