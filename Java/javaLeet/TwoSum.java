import java.util.*;
class TwoSum{
    public void twoSum(int[] a,int target,int size){
        int count=0;
        for(int i=0;i<size;i++){
            for(int j=i+1;j<size;j++){
                if(a[i]+a[j]==target){
                    System.out.println(i+" "+j);
                    count++;
                }
            }
        }
        if(count<=0){
            System.out.println(-1);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] a = new int[size];
        for(int i=0;i<size;i++){
            a[i]=sc.nextInt();
        }
        int target = sc.nextInt();
        TwoSum ts = new TwoSum();
        ts.twoSum(a, target,size);
    }
}