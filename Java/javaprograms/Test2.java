/*import java.util*;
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
        int val=(max-1)*(min-1);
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
        int val=ar.max(arr);
        System.out.println();
    }
}
*/
/* 
import java.util.*;
class Book{
    String title,Author,Availability_status;
    int ISBN;
    Book(String title,String Author,int ISBN,String Availability_status){
        this.title=title;
        this.Author=Author;
        this.ISBN=ISBN;
        this.Availability_status=Availability_status;
    }
}
class Member extends Book{
    String Name;
    int Membership_ID;
    Member(String title,String Author,int ISBN,String Availability_status ){
        super(title,Author,ISBN,Availability_status);
        this.Name=Name;
    }
        void display(){
            String Availability_status="Yes";
            System.out.println("Title: "+title+", Author: "+Author+", ISBN: "+ISBN+", Available: "+Availability_status);
            System.out.println("Book issued successfully.");
        }
        void displayAfterIssue(){
            String Availability_status="No";
            System.out.println("Title: "+title+", Author: "+Author+", ISBN: "+ISBN+", Available: "+Availability_status);
            System.out.println("Book returned successfully.");
        }
         void displayAfterReturn(){
            String Availability_status="Yes";
            System.out.println("Title: "+title+", Author: "+Author+", ISBN: "+ISBN+", Available: "+Availability_status);
        }
}
class Test2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String t=sc.nextLine();
        String a=sc.nextLine();
        int i=sc.nextInt();
        String avaiability=sc.nextLine();
        Member m = new Member(t,a,i,avaiability);
        m.display();
        m.displayAfterIssue();
        m.displayAfterReturn();
    }
}*/
/* 
import java.util.*;
class Person{
    String name;
    int age;
    Person(String name,int age){
        this.name=name;
        this.age=age;
    }
    void displayDetails(){
        System.out.println(name+" "+age);
    }
}
class Employee extends Person{
    String employeeId;
    String department;
    Employee(String name,int age,String employeeId,String department){
        super(name,age);
        this.employeeId=employeeId;
        this.department=department;
    }
    void displayDetails() {
        System.out.println("Employee Details");
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Department: "+department);
    }
}
class Intern extends Person{
    String university;
    int internshipDuration;
    Intern(String name,int age,String university,int internshipDuration){
        super(name,age);
        this.university=university;
        this.internshipDuration=internshipDuration;
    }
    void displayDetails() {
        System.out.println("Intern Details");
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("University: "+university);
        System.out.println("Internship Duration: "+internshipDuration+" months");
    }
}
class Test2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name=sc.next();
        int age=sc.nextInt();
        String eid=sc.next();
        String dep=sc.next();
        String n2=sc.next();
        int age2=sc.nextInt();
        String uni=sc.next();
        int dur=sc.nextInt();
        Employee e = new Employee(name,age,eid,dep);
        e.displayDetails();
        Intern i = new Intern(n2,age2,uni,dur);
        i.displayDetails();
    }
}
*/
/* 
import java.util.*;
class Pair{
    int pairs(int[] a,int sum){
        int len=a.length;
        int flag=0;
        for(int i=0;i<len;i++){
            for(int j=i+1;j<len;j++){
                if(a[i]+a[j]==sum){
                    return i ;
                }
            }
        }
        return -1;
    }
}
class Test2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        for(int i=0;i<4;i++){
            arr[i]=sc.nextInt(i);
        }
        int sum=sc.nextInt();
        Pair p = new Pair();
        p.pairs(arr,sum);
    }
}*/
/* 
interface Movable{
    void move();
 }
 class Car implements Movable{
     public void move(){
         System.out.println("The car moves on roads.");
     }
 }
 class Bicycle implements Movable{
     public void move(){
         System.out.println("The bicycle is pedaled on roads or tracks.");
     }
 }
 class Boat implements Movable{
    public  void move(){
         System.out.println("The boat sails on water.");
     }
 }
 class Test2{
     public static void main(String[] args){
         Car c = new Car();
         c.move();
     }
 }
*/
/* 
import java.util.*;
interface Company{
    void pay(int amt);
    double refund(double amt);
}
class CreditCardPayment implements Company{
    double amt;
    CreditCardPayment(double amt){
        this.amt=amt;
    }
    public int pay(int a){
        return a;
    }
    public double refund(int amt){
        return amt*0.5;
    }
    
}
class  PayPalPayment implements Company{
    double amt;
    PayPalPayment(double amt){
        this.amt=amt;
    }
    public int pay(int a){
        return a;
    }
    public double refund(int amt){
        return amt*0.5;
    }
}
class CryptoPayment implements Company{
    double amt;
    CryptoPayment(double amt){
        this.amt=amt;
    }
    public int pay(int a){
        return a;
    }
    public double refund(int amt){
        return amt*0.5;
    }
}
class Test{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a1= sc.nextInt();
        int a2= sc.nextInt();
        int a3= sc.nextInt();
        CreditCardPayment cp = new CreditCardPayment(a1);
        PayPalPayment pp = new PayPalPayment(a2);
        CryptoPayment cyp= new CryptoPayment(a3);
        System.out.println("Paid "+cp.pay(a1)+" using Credit Card.");
        System.out.println("Paid "+pp.pay(a2)+" using PayPal.");
        System.out.println("Paid "+cyp.pay(a3)+" using Cryptocurrency.");
        System.out.println("Refunded "+cp.refund(a1)+" to Credit Card.");
        System.out.println("Refunded "+pp.refund(a2)+" to PayPal.");
        System.out.println("Refunded "+cyp.refund(a3)+" in Cryptocurrency.");
    }
}*/
/* 
import java.util.Arrays;
import java.util.*;
class Test{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String input1 = sc.nextLine();
        String[] a=input.split(" ");
        String[] a1 = input1.split(" ");
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a1.length;j++){

            }
            
        }
        
    }
}*/
// import java.util.*;
// class Test{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         String s1=sc.nextLine();
//         String s2=sc.nextLine();
//         String[] a1=s1.split(" ");
//         String[] a2=s2.split(" ");
//         for(int i=0;i<a1.length;i++){
//             for(int j=0;j<a2.length;j++){
//                 if(a1[i]==a2[j]){
//                     System.out.print(a1[i]+" ");
//                 }
//             }
//         }
//     }
// }
//sugar flour eggs butter milk
//flour butter milk cocoa vanilla 
/* 
import java.util.*;
class Test2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] a = s.split(" ");
        String rev="";
        for(int i=0;i<a.length;i++){
            StringBuilder sb = new StringBuilder(a[i]);
            rev+=sb.reverse()+" ";
        }
        System.out.println(rev);
    }
}*/
/* 
import java.util.*;
class Test{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] a = new int[size];
        for(int i=0;i<size;i++){
            a[i]=sc.nextInt();
        }
        int count=0;
        int count1=0;
        boolean frequency = false;
        int num=0;
        for(int i=0;i<size;i++){
            for(int j=i+1;j<size;j++){
                if(a[i]==a[j]){
                   count+=1;
                   frequency=true;
                   num=a[i];
                }
                else{
                    count1+=1;
                }
                
            }
        }
        if(count!=0 && count1!=0){
            if(frequency==true){
                System.out.println(num);
            }
            else{
                System.out.println("-1");
            }
        }
    }
}
*/
/* 
import java.util.*;
class Test{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] a = new int[size];
        for(int i=0;i<size;i++){
            a[i]=sc.nextInt();
        }
        int count=0;
        boolean frequency = false;
        int num=0;
        for(int i=0;i<size;i++){
            for(int j=i+1;j<size;j++){
                if(a[i]==a[j]){
                   count+=1;
                   frequency=true;
                   num=a[i];
                }
            }
        }
        if(frequency==false){
            System.out.println("-1");
        }
        else{
            System.out.println(num);
        }
    }
}*/
/* 
class Test2{
    public static void main(String[] args) {
        for(int i=0;i<6;i++){
            System.out.println("Happy birthda");
        }
    }
}*/
// class Test2{
//     public static void main(String[] args) {
//         for(int i=0;i<100;i++){
//             if(i%11==0){
//                 continue;
//             }
//             else{
//                 System.out.print(i+" ");
//             }
//         }
//     }
// }

// import java.util.*;
// class Test{
//     public static void main(String[]args){
//         ArrayList<String> list =new ArrayList<String>();
//         Scanner sc = new Scanner(System.in);
//         int choice;
//         do{
//             System.out.println("Grocery List Manager");
//             System.out.println("1. Add Item");
//             System.out.println("2. Remove Item");
//             System.out.println("3. View List");
//             System.out.println("4. Exit");
//             System.out.print("Enter your choice: ");
//             choice=sc.nextInt();
//             switch(choice){
//                 case 1:
//                     System.out.print("Enter item to add: ");
//                     String item=sc.next();
//                     System.out.println(item+" added to the list.");
//                     break;
//                 case 2:
//                     System.out.print("Enter item to remove: ");
//                     String delete_item=sc.next();
//                     System.out.println(delete_item+" removed from the list.");
//                     break;
//                 case 3:
//                     System.out.println("Your Grocery List:");
//                     for (String listItems : list) {
//                         System.out.println(listItems);
//                     }
//                     break;
//                 case 4:
//                     System.out.println("Exiting... Have a great day!");
//                     break;
//                 default:
//                 System.out.println("Default Choice");
//             }
//         }while(choice!=4);
//     }
// }
// import java.util.*;
// class Test{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         String input=sc.next();
//         for(int i=0;i<input.length();i++){
//             char ch =input.charAt(i);
//             for(int j=0;i<5;i++){
//                 for(int k=i+1;k<=j;k++){
//                     System.out.print(ch);
//                 }
//             }
//         }
//     }
// }
/*import java.util.*;
class Test{
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        ArrayList <String> list=new ArrayList<>();
        int choice;
        do{
            System.out.println("Contact List Manager");
            System.out.println("1. Add Contact");
            System.out.println("2. Remove Contact");
            System.out.println("3. View All Contacts");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.print("Enter contact name to add: ");
                    String member=sc.next();
                    list.add(member);
                    System.out.println(member+" added to the contact list.");
                    break;
                case 2:
                    System.out.print("Enter contact name to remove: ");
                    String del_member=sc.next();
                    list.remove(del_member);
                    System.out.println(del_member+" removed from the contact list.");
                    break;
                case 3:
                    System.out.println("All Contacts:");
                    int i=1;
                    for(String contact:list){
                       System.out.println(i+". "+contact);
                       i++;
                    }
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                System.out.println("enter valied choice");
            }
        }while(choice!=4);
    }
}*/

/* 
import java.util.*;
class Test2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String input=sc.next();
        int count=0;
        String string="";
        for(int i=0;i<input.length();i++){
            char ch1=input.charAt(i);
            for(int j=1;j<input.length();j++){
                char ch2=input.charAt(j);
                if(ch1==ch2){
                    count=count+1;
                }
            }
            string+=ch1;
            string+=count;
        }
        System.out.println(string);
    }
}
*/
/* 
import java.util.*;
class Test2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        String[] a1=s1.split(" ");
        String[] a2=s2.split(" ");
        LinkedHashSet <String> set=new LinkedHashSet<>();
        for(int i=0;i<a1.length;i++){
            set.add(a1[i]);
        }
        for(String s:set){
            int c=1;
            for(int j=0;j<a2.length;j++){
                if(s==a2[j]){
                    c=c+1;

                }
            }
            System.out.println(s+" "+c);
        }
    }
}*/
/* import java.util.*;
class Test{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String input=sc.next();
        int count=0;
        for(int i=0;i<input.length();i++){
            char ch = input.charAt(i);
          if(ch=='-' || ch=='+'){
                if(ch=='.'){
                    count+=1;
                }
            }
        }
        if(count!=0){
            System.out.println("is valied");
        }
    }
}*/
// import java.util.*;
// class Test{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int num=1;
//         int input=sc.nextInt();
//         for(int i=1;i<=input;i++){
//             for(int j=1;j<=i;j++){
//                 for(char ch='A';ch>='Z';ch++){
//                     System.out.print(ch+"*"+num);
//                     num++;
//                 }
//             }
//             System.out.println();
//         }
//     }
// }
/* 
import java.util.*;
public class Test2{
    public static void main(String[] args) {
        ArrayList <Integer> list1=new ArrayList<Integer>();
        ArrayList <Integer> list2=new ArrayList<Integer>();
        list1.add(10);
        list1.add(20);
        System.out.println("List 1: "+list1);
        list1.add(30);
        list1.add(40);
        list1.add(50);
        list1.addAll(1, list2);
        Collections.sort(list1);

    // Printing list 2
    System.out.println("list2 : " + list2);

    // Removes an element from list 1 (from index 1)
    list1.remove(1);

    // Printing list 1
    System.out.println("list1 after removing an element: " + list1);

    // get() method
    System.out.println("list1 using get() : " + list1.get(2));

    // Replacing element
    list1.set(0, 50);

    // Printing the list 1
    System.out.println("list1 : " + list1);

    Iterator<Integer> iterator=list1.iterator();
    while(iterator.hasNext()){
        System.out.println(iterator.next());
    }
  }
}
*/
// 
// import java.io.*;

// public class Test2 {
//     public static void main(String[] args) {
//         String data = "Hello, DataOutputStream!";
//         try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("data.txt"))) {
//             dos.writeBytes(data);
//         } catch (IOException e) {
//             e.printStackTrace();
//         }

//         try (FileInputStream fis = new FileInputStream("data.txt")) {
//             System.out.println("Number of bytes: " + fis.available());
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }
// }

// 

import java.util.*;
class Test2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       String str=sc.nextLine();
       StringBuilder res=new StringBuilder();
       int l=0;
       int r=str.length();
       while(l<r){
           int j=l;
           while(j<r&&str.charAt(j)==str.charAt(l)){
               j++;
           }
           res.append(str.charAt(l)).append(j-l);
           l=j;
       }
       void default(){
         int a;
       }
       default();
       System.out.println(a); 
    }
}
