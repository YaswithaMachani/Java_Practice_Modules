/*import java.util.*;
class MoveZeros{
    public void movezeros(int[] a,int target,int size){
        for(int i=0;i<size;i++){
            if(a[i]==0){
                int temp=a[i];
                a[i]=a[i+1];
                a[i+1]=temp;
                }
        }
        for(int i=0;i<size;i++){
            System.out.println(a[i]);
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
        MoveZeros mz = new MoveZeros();
        mz.movezeros(a, target,size);
    }
}*/
import java.util.Scanner;

class MoveZeros {
    public void moveZeros(int[] a, int size) {
        for (int i = size; i <0; i--) {
            if (a[i] == 0) { // Find a zero
                for (int j = i-1; j >= 0; j--) { // Find a non-zero to swap with
                    if (a[j] != 0) {
                        // Swap zero with the next non-zero element
                        int temp = a[i];
                        a[i] = a[j];
                        a[j] = temp;
                        break; // Move to the next position after swapping
                    }
                }
            }
        }

        // Print the updated array
        for (int i = 0; i < size; i++) {
            System.out.print(a[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();

        int[] a = new int[size];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }

        MoveZeros mz = new MoveZeros();
        mz.moveZeros(a, size);
    }
}
