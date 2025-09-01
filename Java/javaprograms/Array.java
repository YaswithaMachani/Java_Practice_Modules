// class Hello
// {
//     public static void main(String[]args)
//     {
//         System.out.println("Hello World");
//     }
// }
//class Hello{
   // public static void main(String[]args){
 //      System.out.println("Hello world");
//         int num=5;
//       System.out.println(num);
//         if (num==5){
//             System.out.println("True");
//         }
//         else{
//             System.out.println("False");
//         }

//     }
// }
// class Calculator{
//   public int add(int n1,int n2){
//     int r=n1+n2;
//     return r;
//   }
// }
// public class text{
//   public static void main(String[] args) {
//     int n1=1;
//     int n2=2;
//     Calculator cal=new Calculator();
//     int result=cal.add(n1,n2);
//     System.out.println(result);
//   }
// }
// class car{
//   public void playMusic(){
//     System.out.println("Music playing");
//   }
//   public String getPen(int cost){
//     if(cost >=10){
//       return "Pen";
//     }
//     else{
//       return "null";
//     }
//   }
// }
// public class text{
//   public static void main(String[] args) {
//     car cars=new car();
//     cars.playMusic();
//     String str=cars.getPen(10);
//     System.out.println(str);
//   }
// }
// class Calulator{
//   public int mul(int n1,int n2){
//       return n1*n2;
//   }
// }
// class text{
//   public static void main(String[] args) {
//     Calulator cal=new Calulator();
//     int res=cal.mul(4,5);
//     System.out.println(res);
//   }
// }
// public class text{
//   public static void main(String[] args) {
//     int num[]={3,4,5,6};
//     //for dynamic input
//     int nums[]=new int[4];
//     for(int i=0;i<4;i++){
//       System.out.println(nums[i]); o/p:[0,0,0,0]
//     }
//   }
// }
// import java.util.*;
// class Student{
//   int rollno;
//   String name;
//   float per;
//   Student(int rollno,String name,float per){
//     this.rollno=rollno;
//     this.name=name;
//     this.per=per;
//   }
//   void display(){
//     System.out.println("id="+rollno);
//     System.out.println("name="+name);
//     System.out.println("per="+per);
//   }
// }
// class Array{
//   public static void main(String...args){
//     Scanner s=new Scanner(System.in);
//     Student s1=new Student(s.nextInt(),s.next(),s.nextFloat());
//     s1.display();
//   }
// }

// class Area{
//   float areac;
//   int areas;
//   int arear;
//   Area(int radius){
//     float pi=3.14f;
//     float areac=(float)(pi*radius*radius);
//   }
//   Area(float side){
//     int areas=(int)(side*side);
//   }
//    Area(int length,int breadth){
//      int arear= (length*breadth)/2;
//   }
//   void display(){
//     System.out.println("Area of circle:"+areac);
//     System.out.println("Area of square:"+areas);
//     System.out.println("Area of rectangle:"+arear);
//   }
// }
//  class Array{
//   public static void main(String[] args) {
//   Area a=new Area(2);
//   Area a1=new Area(2.4f);
//   Area a2=new Area(2,5);
//   a.display();
//   }
// }


/* 
import java.util.*;
class Batsman{
    private String name;
    private int age;
    private int runs;
    public Batsman(String name,int age,int runs){
        this.name=name;
        this.age=age;
        this.runs=runs;
    }
    public int getRuns(){
        return runs;
    }
    public void printDetails(){
        System.out.println("Name of Batsman = "+ name);
        System.out.println("Age = "+age);
        System.out.println("Scored Runs = "+runs);
    }
}
public class Array{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size: ");
        int size = sc.nextInt();
        Batsman[] batsmen = new Batsman[size];
        for(int i=0;i<size;i++){
            sc.nextLine();
            System.out.println("Enter name of batsman: ");
            String name = sc.nextLine();
            System.out.println("Enter age of batsman: ");
            int age=sc.nextInt();
            System.out.println("Enter total runs scored by batsman till date: ");
            int runs=sc.nextInt();
            batsmen[i] = new Batsman(name,age,runs);
        }
        Batsman topScore = batsmen[0];
        for(int i=1;i<batsmen.length;i++){
            if(batsmen[i].getRuns()>topScore.getRuns()){
                topScore=batsmen[i];
            }
        }
        System.out.println("The details of the batsman with largest runs are: ");
        topScore.printDetails();
    }
}*/
import java.util.*;
class Array{
    public int Max(int[] a){
        int max1=a[0];
        int max2=a[0];
        for(int i=0;i<4;i++){
            if(a[i]>max1){
                max2=max1;
                max1=a[i];
            }
            if(a[i]>max2 && a[i]<max1){
                max2=a[i];
            }
        }
        int val=(max1-1)*(max2-1);
        return val;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        for(int i=0;i<4;i++){
            arr[i]=sc.nextInt();
            System.out.println();
        }
        Array ar = new Array();
        int value=ar.Max(arr);
        System.out.println(value);
    }
}
