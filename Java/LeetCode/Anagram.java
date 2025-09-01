// import java.util.Arrays;

// public class Anagram{
//     public boolean anagram(String s,String s1){
//         char a1[]=s.toCharArray();
//         char a2[]=s1.toCharArray();
//         Arrays.sort(a1);
//         Arrays.sort(a2);
//         if(Arrays.equals(a1,a2)){
//             return true;
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         String s="god";
//         String s1="dog";
//         System.out.println(anagram(s,s1));
//     }
// }


// import java.util.Arrays;
// public class Anagram{
//     public static void main(String[] args) {
//         String arr[]={"ate","eat","sea","eas","tea"};
//         for(int i=0;i<arr.length;i++){
//             for(int j=i;j<arr.length;j++){
//                 char a1[]=arr[i].toCharArray();
//                 char a2[]=arr[j].toCharArray();
//                 Arrays.sort(a1);
//                 Arrays.sort(a2);
//                 if(Arrays.equals(a1, a2)){
//                     if(arr[i]!=arr[j]){
//                         System.out.println("["+arr[i]+","+arr[j]+"]");
//                     }
//                 }
//                 else{
//                     System.out.println("");
//                 }
//             }
//         }
//     }
// }

// import java.util.*;
// public class Anagram{
//     public static void main(String[] args) {
//         int maxlen=0;
//         int arr[]={1,3,2,5,2,4,1};
//         int length=arr.length;
//         for(int i=0;i<length;i++){
//             for(int j=i+1;j<length;j++){
//                 int len=Math.min(arr[i], arr[j]);
//                 int breadth=j-i;
//                 int area=len*breadth;
//                 maxlen=Math.max(maxlen, area);
//             }
//         }
//         System.out.println(maxlen);
//     }
// }

// public class Anagram{
//     public static void main(String[] args) {
//         int arr[]={1,2,3,4,5,6,7};
//         int ele=5;
//         int index=0;
//         for(int i=0;i<arr.length;i++){
//             if(arr[i]==ele){
//                 index=5;
//             }
//         }
//         if(index>1){
//             for(int i=0;i<arr.length;i++){
//                 if(i==index){
//                     arr[i-1]=arr[i];
//                 }
//             }
//         }
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//     }
// }

// public class Anagram{
//     public boolean isHappy(int n){
//        int sum=0;
//        while(n>0){
//         int digit=n%10;
//         sum+=digit*digit;
//         n=n/10;
//        }
//        if(sum==1){
//         return true;
//        }
//        else if(sum==4){
//         return false;
//        }
//        else{
//         return isHappy(sum);
//        }
//     }
//     public static void main(String[] args) {
//         Anagram a = new Anagram();
//         int n = 100;
//         System.out.println(a.isHappy(n));
//     }
// }

// import java.util.*;
// public class Anagram {
//     public static void main(String[] args) {
//         String arr[] = {"ate", "eat", "sea", "eas", "tea"};
//         Map<String, List<String>> anagramMap = new HashMap<>();

//         for (String str : arr) {
//             char[] charArray = str.toCharArray();
//             Arrays.sort(charArray);
//             String sortedStr = new String(charArray);

//             if (!anagramMap.containsKey(sortedStr)) {
//                 anagramMap.put(sortedStr, new ArrayList<>());
//             }
//             anagramMap.get(sortedStr).add(str);
//         }

//         for (List<String> anagrams : anagramMap.values()) {
//             if (anagrams.size() > 1) {
//                 System.out.println(anagrams);
//             }
//         }
//     }
// }

// import java.util.*;
// public class Anagram {
//     public static void main(String[] args) {
//       String pattern="abba";
//         String str="dog cat cat dog";
//         String[] words = str.split(" ");
//         Map<Character, Integer> patternMap = new HashMap<>();
        
//         for (char c : pattern.toCharArray()) {
//             patternMap.put(c, patternMap.getOrDefault(c, 0) + 1);
//         }
        
//         for (String word : words) {
//             Map<Character, Integer> wordMap = new HashMap<>();
//             for (char c : word.toCharArray()) {
//                 wordMap.put(c, wordMap.getOrDefault(c, 0) + 1);
//             }
//             if (wordMap.equals(patternMap)) {
//                 System.out.println(word);
//             }
//         }
//     }
// }

class Solution {
    public String addStrings(String num1, String num2) {
        // int num=0;
        // for(char ch:num1.toCharArray()){
        //     num=num*10+(ch-'0');
        // }
        // int n=0;
        // for(char c:num2.toCharArray()){
        //     n=n*10+(c-'0');
        // }
        // int res=n+num;
        // String r=Integer.toString(res);
        // return r;
        int n1=Integer.parseInt(num1);
        int n2=Integer.parseInt(num2);
        int r=n1+n2;
        String res=Integer.toString(r);
        return res;
    }
}
