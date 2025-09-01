import java.util.*;
public class MoveZerosToFront {
    public static void printArray(int[] arr,int n){
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void Movezeros(int arr[],int n){
        int j=n-1;
        for(int i=n-1;i>=0;i--){
            if(arr[i]!=0 && arr[j]==0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
            if(arr[j]!=0){
                j--;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");
        int size=sc.nextInt();
        int[] arr = new int[size];
        System.out.println("enter array elements:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("array elements are:");
        printArray(arr, size);
        Movezeros(arr,size);
        System.out.println("Array after moving zeros to front:");
        printArray(arr, size);

    }
}

