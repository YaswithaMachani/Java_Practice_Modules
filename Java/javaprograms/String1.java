/* 
import java.util.*;
class String1{
    public static void main(String []args){
        Scanner s = new Scanner(System.in);
        String original= s.next();
        int len=original.length();
        if((original.substring(0,len/2)).equals(original.substring(len/2))){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}*/
/* 
import java.util.*;
class String1{
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        String str = s.next();
        int j=0;
        int len=str.length();
        for(int i=len;i>=0;i--){
            if(str[i]!='-' && str[j]=='-'){
                String temp=str[i];
                str[i]=str[j];
                str[j]=temp;
            }
            if(str[j]!="-"){
                j--;
            }
        }

    }
}*/
/* 
import java.util.*;
public class String1{
    public static String moveHyphensToEnd(String input){
        StringBuilder withoutHyphens = new StringBuilder();
        int hyphenCount = 0;
        for(char c : input.toCharArray()){
            if(c=='-'){
                hyphenCount++;
            }
            else{
                withoutHyphens.append(c);
            }
        }
        for(int i=0;i<hyphenCount;i++){
            withoutHyphens.append('-');
        }
    return withoutHyphens.toString();
}
public static void main(String []args){
    Scanner sc=new Scanner (System.in);
    String input = sc.next();
    String res=moveHyphensToEnd(input);
    System.out.println(res);
}
}*/
/* 
import java.lang.*;
import java.util.*;
class String1{
    public String isPalindrome(String s1){
        int len=s1.length();
        int start = 0;
        int end = len-1;
        while(start <end){
            if(s1.charAt(start)==s1.charAt(end)){
                return "true";
            }
            start++;
            end--;
        }
        return "false";
    }
    public static void main(String[]a){
        Scanner sc = new Scanner(System.in);
        String s1=new String(sc.next());
        String1 str = new String1();
        String res = str.isPalindrome(s1);
        System.out.println(res);

    }
}
*/
/* 
class String1{
    public static void main(String[] args) {
        String s1="HELLO";
        String s2=new String("hello");
        System.out.println("hashcode  "+s1.hashCode());
        System.out.println("hashcode  "+s2.hashCode());
        if(s1.equalsIgnoreCase(s2)){
            System.out.println("Both are equal");
        }
        else{
            System.out.println("Not equal");
        }
    }
}
*/
/*
import java.util.*;
class String1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = new String(sc.next());
        char ch[]=str.toCharArray();
        int numCnt=0;
        int charCnt=0;
        for(int i=0;i<str.length();i++){
            if(Character.isAlphabetic(ch[i])){
                numCnt++;
            }
            else{
                charCnt++;
            }
        }
        System.out.println(numCnt);
        System.out.println(charCnt);

    }
}
 */
/* 
import java.util.*;
class String1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = new String(sc.next());
        char[] ch=str.toCharArray();
        char[] vowel = {'a','e','i','o','u'};
        int vowelCnt=0;
        int conCnt=0;
        for(int i=0;i<str.length();i++){
            for(int j=0;j<5;j++){
                if(ch[i]==vowel[j]){
                    vowelCnt++;
                }
            }
        }
        System.out.println(vowelCnt);
    }
}
*/
/* 
import java.util.*;
class Test{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next()
        String s1 = new String(s);
        int parts = sc.nextInt();
        int len=s1.length();
        if (len%parts==0){
            String str1=s1.substring(0,);
            String str2=s1.substring(len/parts);
            System.out.println(str1+" "+str2);
        }
        else{
            System.out.println("-1");
        }
    }
}*/
/* 
import java.util.*;
class String1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        int sum=0;
        StringTokenizer st = new StringTokenizer(input);
        while(st.hasMoreTokens()){
            int num = Integer.parseInt(st.nextToken());
            System.out.println(num);
            sum=sum+num;
        }
        System.out.println(sum);
    }
}*/
/* 
import java.util.*;
class String1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int len=s.length();
        int flag=0;
        for(int i=0;i<len;i++){
            for(int j=i+1;j<len;j++){
                char ch = s.charAt(i);
                char ch2 = s.charAt(j);
                    if(ch==ch2){
                        flag=1;
                        System.out.println(ch);
                    }
            }
            break;
        }
        if(flag==0){
            System.out.println("null");
        }
    }
}*/
/*
import java.util.*;
class String1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = new String();
        String[] arr = s.split(" ");
        Stack <Integer> st = new Stack();
        for(int i=0;i<arr.length;i++){
            st.push(Integer.parseInt(arr[i]));
        }
        for(int j=arr.length-1;j>=0;j--){
            System.out.print(st.pop()+" ");
        }
    }
}
    */
    import java.util.*;
    class String1{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String s = sc.next();
            int len=s.length();
            int sum=0;
            String digit="";
            for(int i=0;i<len;i++){
                char ch=s.charAt(i);
                if(Character.isDigit(ch)){
                    digit=digit+ch;
                }
            }
            Integer.parseInt(digit);
            System.out.println(digit);
            
        }
    }
