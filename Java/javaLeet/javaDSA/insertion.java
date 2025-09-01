
/* 
import java.util.*;
public class insertion {
    public static void printArray(int[] a){
        System.out.println("Array befre insertion:");
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }
    public static void insertElement(int[] a){
        Scanner s=new Scanner(System.in);
        int pos=s.nextInt();
        int element=s.nextInt();
        if(pos>=a.length||pos<=0){
            System.out.println("Invalied position");
        }
        else{
            for(int i=a.length;i>=pos;i--){
                a[i]=a[i-1];
            }
            a[pos-1]=element;
            a.length=a.length+1;
            System.out.println("Array after insertion:");
            for(int i=0;i<a.length;i++){
                System.out.print(a[i]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int[] a={1,2,35,6,7};
        printArray(a);
        insertElement(a);
    }
}
    */
import java.util.Scanner;
public class insertion {
    public static void printArray(int[] a, int size) {
        System.out.println("Array before insertion:");
        for (int i = 0; i < size; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
    public static void insertElement(int[] a, int size) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter position (1-based) to insert the element: ");
        int pos = s.nextInt();
        System.out.print("Enter element to insert: ");
        int element = s.nextInt();

        if (pos < 1 || pos > size + 1) {
            System.out.println("Invalid position");
        } else {
                // Shift elements to the right
            for (int i = size; i >= pos; i--) {
                a[i] = a[i - 1];
            }
                // Insert the new element
            a[pos - 1] = element;
    
                // Increase the size
            size++;
        }
    }
    public static void Array(int[] a, int size) {
        System.out.println("Array after insertion:");
        for (int i = 0; i < size; i++) {
            System.out.print(a[i] + " ");
        }
            System.out.println();
    }

    public static void main(String[] args) {
        int[] a = new int[10]; // Create an array with a fixed size
        int size = 5; // Initial number of elements
            // Initialize the array with some values
        a[0] = 1;
        a[1] = 2;
        a[2] = 35;
        a[3] = 6;
        a[4] = 7;
        printArray(a, size);
        insertElement(a, size);
        Array(a,size);
    }
}

    
