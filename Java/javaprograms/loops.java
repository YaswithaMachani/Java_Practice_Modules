/*  public class loops {
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){                      
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }

    }
}
1
1 2
1 2 3
1 2 3 4
1 2 3 4 5
*/
/* 
public class loops {
    public static void main(String[] args) {
        for(int i=1; i<=5; i++) {
            for(int j=i; j>=1; j--) {  // Changed j<=1 to j>=1
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
1 
2 1 
3 2 1 
4 3 2 1 
5 4 3 2 1 
*/
/*
public class loops {
    public static void main(String[] args) {
        int num = 1;
        for (int i = 1; i <= 5; i++) {  // Number of rows
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }
}
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15
*/
/*
public class loops{
    public static void main(String[] args) {
        int num=1;
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(num*num+" ");
                num++;
            }
            System.out.println();
        }
    }
}
1 
4 9 
16 25 36 
49 64 81 100 
121 144 169 196 225
*/
/*
public class loops{
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(i==1||i==5||j==1||j==5){
                    System.out.print("$"+" ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
$ $ $ $ $ 
$       $ 
$       $ 
$       $ 
$ $ $ $ $ 

*/
/* 
public class loops{
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(i==1||i==5||j==1||j==5||i==j||j==(5-i+1)){
                    System.out.print("$"+" ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
$ $ $ $ $ 
$ $   $ $ 
$   $   $ 
$ $   $ $ 
$ $ $ $ $ 
*/
/* 
public class loops{
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5-i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=5;k++){
                System.out.print("$");
            }
            System.out.println(" ");
        }
        
    }       
}
    $$$$$
   $$$$$
  $$$$$
 $$$$$
$$$$$
*/
/* 
class loops{
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                if(i==5||i==j||j==1){
                    System.out.print("#");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
#
##
# #
#  #
##### 
*/
/* 
class loops{
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            for(int j=i;j<=(5);j++){
                System.out.print("$");
            }
            System.out.println();
        }
    }
}
$$$$$
$$$$
$$$
$$
$ */
/* 
import java.util.*;
public class loops{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<=0){
            System.out.println(-1);
        }
        else{
            for(int i=1;i<=n;i++){
                for(int j=1;j<=i;j++){
                    if(j%2==0){
                        System.out.print("# ");
                    }
                    else{
                        System.out.print("* ");
                    }
                }
                System.out.println();
            }
        }
    }
}
*
* #
* # *
* # * #
* # * # *
*/
/* 
import java.util.*;
public class loops{
    double r;
    int s;
    int l,b,a;
    public void area(double r){
        this.r=r;
        r=Math.PI*r*r;
    }
    public void area(int s){
        this.s=s;
        s=s*s;
    }
    public void area(int l,int b){
        this.l=l;
        this.b=b;
        a=l*b;
    }
    void display(){
        System.out.println("Area of circle is:"+r);
        System.out.println("Area of square is:"+s);
        System.out.println("Area of rectangle:"+a);
    }
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        loops t = new loops();
        System.out.println("Enter radius: ");
        double r = sc.nextDouble();
        System.out.println("Enter side: ");
        int s = sc.nextInt();
        System.out.println("Enter length and breadth: ");
        int l = sc.nextInt();
        int b = sc.nextInt();
        t.area(r);
        t.area(s);
        t.area(l,b);
        t.display();
    }
}*/
// import java.util.Scanner;
// class Test{
//     public static void main(String []args){
//         Scanner sc = new Scanner(System.in);
//         int row=sc.nextInt();
//         int col =sc.nextInt();
//         for(int i=1;i<=row;i++){
//             for(int j=1;j<=col;j++){
//             System.out.print("";
//             }
//         }
        
//     }
// }
