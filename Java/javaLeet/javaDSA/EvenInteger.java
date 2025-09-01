import java.util.*;
public class EvenInteger {
    public static void printArray(int[] a) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static int[] removeEven(int[] a) {
        int oddCount = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 != 0) {
                oddCount++;
            }
        }
        int[] result = new int[oddCount];
        int idx = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 != 0) {
                result[idx] = a[i];
                idx++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Size:");
        int size = sc.nextInt();
        int[] a = new int[size];
        for(int i=0;i<size;i++){
            a[i]=sc.nextInt();
        }
        printArray(a);
        int[] res = removeEven(a);
        System.out.println(Arrays.toString(res));
    }
}
//RIGHT CODE***************************************************************************
// import java.util.Arrays;
// public class EvenInteger{
//     public static void printArray(int []a){
//         int n=a.length;
//         for(int i=0;i<n;i++){
//             System.out.print(a[i]+" ");
//         }
//         System.out.println();
//     }
//     public static int[] removeEven(int[]a){
//         int oddCount=0;
//         for(int i=0;i<a.length;i++){
//             if(a[i]%2!=0){
//                 oddCount++;
//             }
//         }
//         int[] result=new int[oddCount];
//         int idx=0;
//         for(int i=0;i<a.length;i++){
//             if(a[i]%2!=0){
//                 result[idx]=a[i];
//                 idx++;
//             }
//         }
//         return result;
//     }
//     public static void main(String[] args) {
//         int[] a={1,2,3,4,5,6};
//         printArray(a);
//         int[] res=removeEven(a);
//         System.out.println(Arrays.toString(res));
//     }
// }
/* 
Breakdown of Output
Printing the Original Array:

The printArray(a) method is called, which prints the elements of array a.
The output for this will be:
Copy code
1 2 3 4 5 6 
Removing Even Numbers:

The removeEven(a) method counts the odd numbers in the array {1, 2, 3, 4, 5, 6}. The odd numbers are 1, 3, and 5, so oddCount becomes 3.
It creates a new array result of size 3 and fills it with the odd numbers, resulting in {1, 3, 5}.
Printing the Resulting Array:

The line System.out.println(res); does not print the contents of the array. Instead, it prints the reference (memory address) of the array. 
In Java, when you print an array directly, it calls the toString() method, which returns a string representation of the object's memory address, not the contents.
So, the output of System.out.println(res); will look something like this (exact output may vary):
graphql
Copy code
[I@15db9742
This string represents the type and memory address of the array.
Correct Output Summary
After running the code as it is, you will see:
kotlin
Copy code
1 2 3 4 5 6 
[I@15db9742  // This is an example; your output will have a different memory address
Correct Way to Print the Resulting Array
To print the contents of the resulting array res, you should use Arrays.toString(res):

Import the Arrays class:

java
Copy code
import java.util.Arrays;
Modify the print statement in main:

java
Copy code
System.out.println(Arrays.toString(res));
With these changes, the final output would be:

csharp
Copy code
1 2 3 4 5 6 
[1, 3, 5]*/