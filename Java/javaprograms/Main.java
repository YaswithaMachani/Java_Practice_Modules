/* import java.util.*;
    class Main{
        public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the sorted array: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the sorted array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter the target sum: ");
        int targetsum=sc.nextInt();
        int l=0;
        int r=n-1;
        while(l<r){
            int sum=arr[l]+arr[r];
            if(sum==targetsum){
                System.out.println(arr[l]+", "+arr[r]);
                break;
            }
            else if(sum<targetsum){
                l++;
            }
            else if(sum>targetsum){
                r--;
            }
            else{
                System.out.println("No valid pair found.");
                break;
            }
        }
        
    }
}
*/
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       String str=sc.next();
       StringBuilder res=new StringBuilder();
       int l=0;
       int r=str.length();
       while(l<r){
           int j=i;
           while(j<n&&str.charAt(j)==str.charAt(i)){
               j++;
           }
           result.append(s.charAt(i).append(j-i));
           i=j;
           System.out.println("Compressed Length: "+res.toString().length());
           System.out.println("Compressed Characters: "+res.toString());
           
       }
    }
}