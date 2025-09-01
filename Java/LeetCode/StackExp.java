import java.util.*;
public class StackExp{
    private static Stack<Integer>s;
    private static Stack<Integer>ms;
    public static void pushStack(int i){
        s.push(i);
        if(ms.isEmpty()){
            ms.push(i);
        }
        else{
            if(ms.peek()>=1){
                ms.push(i);
            }
        }
    }
    public static int popStack(int i){
        s.pop();
        if(!ms.isEmpty()){
            return ms.pop();
        }
        ms.peek();
        return ms.pop();
    }
    public static int getMin(){
        return ms.peek();
    }
    public static void main(String[] args) {
        StackExp se=new StackExp();
        Scanner sc=new Scanner(System.in);
        int i=sc.nextInt();
        int j=sc.nextInt();
        int k=sc.nextInt();
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        pushStack(i);
        pushStack(j);
        pushStack(k);
        pushStack(a);
        int min=getMin();
        System.out.println(min);
        popStack(b);
        pushStack(c);
        int gm=getMin();
        System.out.println(gm);
    }
}
