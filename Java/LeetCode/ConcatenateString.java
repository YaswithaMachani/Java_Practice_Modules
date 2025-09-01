// public class ConcatenateString {
//     public static void main(String[] args) {
//         int cnt = 1;
//         String res = "";
//         String s = "aabbbbbcccaaaa";
//         for (int i = 1; i < s.length(); i++) {
//             if (s.charAt(i) == s.charAt(i - 1)) {
//                 cnt++;
//             } else {
//                 res += s.charAt(i - 1) + Integer.toString(cnt);
//                 cnt = 1;
//             }
//         }
//         res += s.charAt(s.length() - 1) + Integer.toString(cnt);
//         System.out.println(res);
//     }
// }

// import java.util.*;
// public class ConcatenateString{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         String s=sc.next();
//         HashSet<Character>hs=new HashSet<>();
//         for(char ch:s.toCharArray()){
//             hs.add(ch);
//         }
//         List<Character>l=new ArrayList<>(hs);
//         Collections.sort(l);
//         String res="";
//         for(char ch:l){
//             res+=ch;
//         }
//         System.out.println(res);

        
//     }
// }

// import java.util.*;
// public class ConcatenateString{
//     public static void main(String[]args){
//         Scanner sc=new Scanner(System.in);
//         String s=sc.next();
//         boolean isUnique=true;
//         HashSet<Character>hs=new HashSet<>();
//         for(int i=0;i<s.length()-1;i++){
//             char ch=s.charAt(i);
//             if(hs.contains(ch)){
//                 isUnique=false;
//             }
//             else{
//                 hs.add(ch);
//             }
//         }
//         String res=isUnique==true?"YES":"NO";
//         System.out.println(res);
//     }
// }

import java.util.*;
public class ConcatenateString{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        String s=sc.next();
        List<Character>stack=new Stack<>();
        String res="";
        for(char ch:s.toCharArray()){
            stack.add(ch);
        }
        for(int i=0;i<stack.size()-1;i++){
            char ch1=stack.get(i);
            char ch2=stack.get(i+1);
            if(ch1==ch2){
                res+=ch1;
            }
        }
        System.out.println(res);
    }
}