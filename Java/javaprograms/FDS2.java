import java.util.*;
class FDS2{
    public void numbers(int[] a){
        int zerocnt=0;
        int evencount=0;
        int oddcount=0;
        for(int i=0;i<a.length;i++){
            if(a[i]%2==0){
                evencount++;
            }
            else if(a[i]%2!=0){
                oddcount++;
            }
            else{
                zerocnt++;
            }
        }
        System.out.println("Zeros:"+zerocnt);
        System.out.println("Evennumbers:"+evencount);
        System.out.println("Oddnumbers:"+oddcount);
        
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] a = new int[size];
        System.out.println("Enter an integer");
        for(int i=0;i<size;i++){
            a[i]=sc.nextInt();
        }
        FDS2 t= new FDS2();
        t.numbers(a);
    }
}
