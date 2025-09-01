public class ReverseArray {
    public static void printArray(int a[]){
        System.out.println("Array before reversing");
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }
    public static void reverseArry(int a[]){
        int len=a.length;
        System.out.println("Array after reversing:");
        for(int i=len-1;i>=0;i--){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] a={1,2,3,4,5};
        printArray(a);
        reverseArry(a);
    }
}
