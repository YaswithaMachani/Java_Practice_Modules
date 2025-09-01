
public class SecondMax {
    public static void printArray(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }
    public static int findSecondMax(int[]a){
        int max=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            if(a[i]>max){
                secondMax=max;
                max=a[i];
            }
            else if(a[i]>secondMax&&a[i]!=max){
                secondMax=a[i];
            }
        }
        return secondMax;
    }
    public static int sum(int[] a){
        int Sum=0;
        for(int i=0;i<a.length;i++){
            Sum+=a[i];
        }
        return Sum;
    }
    public static void main(String[] args) {
        int a[]={1,3,5,7,9,5};
        printArray(a);
        int max=findSecondMax(a);
        System.out.println("Max element in array is"+max);
        int sum=sum(a);
        System.out.println("Sum of elements in array is"+sum);
    }
}
