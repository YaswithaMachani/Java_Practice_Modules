/*
public class CircularQueue{
    private int []queue;
    private int front,rear,size;
    public CircularQueue(int capacity){
        this.queue=new int[capacity];
        this.front=-1;
        this.rear=-1;
        this.size=0;
    }
    public boolean isEmpty(){
        return size==0;
    }
    public boolean isFull(){
        return size==queue.length;
    }
    public void enqueue(int value){
        if(isFull()){
            System.out.println("(Queue is full)");
            return ;
        }
        if(value<0){
            System.out.println("(Negative values are not allowed)");
            return;
        }
        if(front==-1){
            front=0;
        }
        rear=(rear+1)%queue.length;
        queue[rear]=value;  
        size++; 
        System.out.println("Enqueued: " + value);
    }
    public void dequeue(int value){
        if(isEmpty()){
            System.out.println("(Queue is empty)");
            return;
        }
        if(front ==rear){
            front=-1;
            rear=-1;
            size=0;
            System.out.println("Dequeued: " + value);
        } 
        else{
            System.out.println("Dequeued: " + queue[front]);
            front=(front+1)%queue.length;
            size--;
        }

    }
    public void display(){
        if(isEmpty()){
            System.out.println("(Queue is empty)");
            return;
        }
        System.out.print("Queue: ");
        for(int i=0;i<size;i++){
            System.out.print(queue[(front+i)%queue.length] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        CircularQueue cq = new CircularQueue(3);
        cq.enqueue(10);
        cq.enqueue(20);
        cq.enqueue(30);
        cq.display();
        cq.dequeue(10);
        cq.display();
        cq.enqueue(40);
        cq.enqueue(50);
        cq.enqueue(60);
        cq.display();
        cq.dequeue(20);
        cq.display();
    }
}
*/
public class CircularQueue{
    private int[]queue;
    private int size;
    public CircularQueue(int capacity){
        this.queue=new int[capacity];
        this.size=0;
    }
    public boolean isEmpty(){
        return size==0;
    }
    public boolean isFull(){
        return size==queue.length;
    }
    public void enqueue(int value){
        if(isFull()){
            System.out.println("(Queue is full)");
            return ;
        }
        if(value<0){
            System.out.println("(Negative values are not allowed)");
            return;
        }
        queue[size] = value;  
        size++; 
        System.out.println("Enqueued: " + value);
    }
    public void dequeue(){
        if(isEmpty()){
            System.out.println("(Queue is empty)");
            return;
        }
        System.out.println("Dequeued: " + queue[0]);
        for(int i=1; i<size; i++){
            queue[i-1] = queue[i];
        }
        size--;
    }
    public void display(){
        if(isEmpty()){
            System.out.println("(Queue is empty)");
            return;
        }
        System.out.print("Queue: ");
        for(int i=0; i<size; i++){
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        CircularQueue cq = new CircularQueue(3);
        cq.enqueue(10);
        cq.enqueue(20);
        cq.display();
        cq.dequeue();
        cq.display();
        cq.enqueue(30);
        cq.display();
        cq.dequeue();
        cq.dequeue();
        cq.display();
        cq.enqueue(20);
        cq.enqueue(10);
        cq.enqueue(20);
        cq.enqueue(40);
        cq.enqueue(70);
        cq.enqueue(90);
        cq.enqueue(100);
        cq.display();
        cq.dequeue();
        cq.display();

    }
}