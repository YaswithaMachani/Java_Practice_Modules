import java.util.Scanner;
public class PatternMatch{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String res="";
        String s=sc.next();
        int len=s.length();
        for(int i=len-1;i>=0;i--){
            char ch=s.charAt(i);
            if(Character.isAlphabetic(ch)){
                res+=ch;
            }
            else if(Character.isDigit(ch)){
                int num=ch-'0';
                String temp="";
                for(int j=0;j<num;j++){
                    temp+=res;
                }
                res=temp;
            }
        }
        StringBuilder sb=new StringBuilder();
        sb.append(res);
        sb.reverse();
        System.out.println(sb);
    }
}

