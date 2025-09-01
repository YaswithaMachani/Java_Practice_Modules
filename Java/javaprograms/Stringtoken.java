/*import java.util.StringTokenizer;

public class Stringtoken {
    public static void main(String[] args) {
        String input = "wish you all happy diwali";

        // Create a StringTokenizer to split the string by spaces
        StringTokenizer tokenizer = new StringTokenizer(input);

        // Display each token (word) in a new line
        while (tokenizer.hasMoreTokens()) {
            System.out.println(tokenizer.nextToken());
        }
    }
}*/
/*import java.util.Scanner;
import java.util.StringTokenizer;

public class Stringtoken{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read a line of integers from the user
        System.out.print("Enter a line of integers: ");
        String input = scanner.nextLine();

        // Initialize a StringTokenizer to split the line by spaces
        StringTokenizer tokenizer = new StringTokenizer(input);

        int sum = 0;

        // Process each token (integer) and calculate the sum
        System.out.println("Integers:");
        while (tokenizer.hasMoreTokens()) {
            // Convert each token to an integer
            int number = Integer.parseInt(tokenizer.nextToken());
            System.out.println(number);
            sum += number; // Add to sum
        }

        // Display the sum of integers
        System.out.println("Sum of integers: " + sum);

        scanner.close();
    }
}*/
import java.util.*;
class Test{
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       String input=sc.next();
       StringTokenizer st = new StringTokenizer(input);
       int n=0;
       while(st.hasMoreTokens()){
           String str = st.nextToken();
           n=n+1;
       }
       String[] arr = new String[n];
       while(st.hasMoreTokens()){
        String s= st.nextToken();
           for(int i=0;i<n;i++){
               arr.charAt(i)=s;

           }
           for(int i=0;i<n;i++){
               for(int j=0;j<n;j++){
                   if (arr.charAt(i)).equals(arr.charAt(j)){
                       arr.charAt(i)="";
                   }
               }
           }
       }
       for(int i=0;i<n;i++){
           System.out.println(charAt(i));
       }
    }
}

