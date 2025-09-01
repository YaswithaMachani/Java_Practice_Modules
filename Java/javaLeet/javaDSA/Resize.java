import java.util.*;
public class Resize{
    public void printArray(int[] arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public int[] resize(int[] arr,int capacity){
        int[] temp = new int[capacity];
        for(int i=0;i<arr.length;i++){
            temp[i]=arr[i];
        }
        return temp;
    }
    public static void main(String[] args) {
        Resize r = new Resize();
        Scanner s = new Scanner(System.in);
        System.out.println("Enter size:");
        int size = s.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter elements:");
        for(int i=0;i<size;i++){
            arr[i]=s.nextInt();
        }
        System.out.println("Size of original array:"+arr.length);
        arr=r.resize(arr,10);
        System.out.println("Size of original array after resiz:"+arr.length);

    }   
}