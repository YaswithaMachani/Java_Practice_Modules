import java.util.HashSet;
import java.util.Scanner;

public class Mindeletion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s="abcabcbb";
        HashSet<String>hs=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(hs.contains(ch)){
                System.out.println(hs);
            }
            else{
                hs.add(ch);
            }
        }
    }
}
