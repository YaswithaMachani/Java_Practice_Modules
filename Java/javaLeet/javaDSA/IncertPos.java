public class IncertPos {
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
    public void insert(int position,int value){
        ListNode node = new ListNode(value);
        if(position==1){
            node.next=head;
            head=node;
        }
        else{
            ListNode previous = head;
            int count=1;
            while(count<position-1){
                previous=previous.next;
                count++;
            }
            ListNode Current = previous.next;
            previous.next=node;
            node.next=Current;
        }
    }
    public static void main(String[] args) {
        IncertPos si= new IncertPos();
        si.display();
        System.out.println("After incertion:");
        si.display();
    
    }
}
