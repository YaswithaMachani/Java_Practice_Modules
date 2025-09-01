// public class bank
// {
//     String name;
//     int acc_no;
//     int amount;
//     public void userDetails(String Name,int Acc,int Amt){
//         name=Name;
//         acc_no=Acc;
//         amount=Amt;
//     }
//     public void Display(){
//         System.out.println(name);
//         System.out.println(acc_no);
//         System.out.println(amount);
//     }
//     public void Deposit(int deposit){
//         System.out.println("your balance is"+amount);
//         amount=amount+deposit;
//         System.out.println("your money after deposit is"+amount);
//     }
//     public void Withdraw(int withdraw){
//         if (amount<withdraw){
//             System.out.println("in sufficient balance");
//         }else
//         {
//             System.out.println("your balance before withdraw"+amount);
//             amount=amount-withdraw;
//             System.out.println("your balance after withdraw"+amount);
//         }
//     }
// }
// public class Text{
//     public static void main(String[] args) {
//         bank obj=new bank();
//         obj.userDetails("yaswitha", 7834, 10000000);
//         obj.Display();
//         obj.Deposit(1000);
//         obj.Withdraw(2000); 
//     }
// }
// public class prime{
//     int i;
//     int n;
//     public void checkMain(int num){
//         for(i=2;i<num/2;i++){
//             if (num%i!=0){
//                 System.out.println("false");
//             }
//             else if (num==1 && num==0){
//                 System.out.println("false");
//             }
//             else{
//                 System.out.println("true");
//             }
//         }
//     }

// }
// public class Text{
//     public static void main(String[]args){
//         prime obj=new prime();
//         obj.checkMain(1);
//     }
// }
// import java.util.*;
// class Person{
//     String name;
//     int age;
//     double per;
//     float weight;
//     Person(String name,int age,float weight,double per){
//         this.name=name;
//         this.age=age;
//         this.per=per;
//         this.weight=weight;
//     }
//     void display(){
//         System.out.println(name);
//         System.out.println(age);
//         System.out.println(per);
//         System.out.println(weight);
//     }
//     public static void main(String[]args){
//         Scanner s=new Scanner(System.in);
//         String n=s.next();
//         int a=s.nextInt();
//         float w=s.nextFloat();
//         double p=s.nextDouble();
//         Person t=new Person(n,a,w,p);
//         t.display();
//     }
// }
// import java.util.*;
// class test{
//     void add(int a,int b){
//         int c=a+b;
//         System.out.println(c);
//     }
//     void add(float a,float b){
//         float c=a+b;
//         System.out.println(c);
//     }
//     void add(double a,double b ){
//         double c=a+b;
//         System.out.println(c);
//     }
// }
// class Test{
//     public static void main(String[] args) {
//         test t=new test();
//         Scanner s=new Scanner(System.in);
//         int a1=s.nextInt();
//         int a11=s.nextInt();
//         float a2=s.nextFloat();
//         float a22=s.nextFloat();
//         double a3=s.nextDouble();
//         double a33=s.nextDouble();
//         t.add(a1,a11);
//         t.add(a2,a22);
//         t.add(a3,a33);  
//     }
// }
/* 
class Item{
    float dis(float price){
        return price;
    }
}
class Book extends Item{
    float dis(float price){
        return price-(price*0.1f);
    }
    void display(String name,int warrenty){
        System.out.println(name);
        System.out.println(warrenty);
    }
}
class Electronics extends Item{
    float dis(float price){
        float discount=price*(0.2f);
        return price-(discount);
    }
    void display(String name,int warrenty){
        System.out.println(name);
        System.out.println(warrenty);
    }
}
public class Test{
    public static void main(String[] args) {
        Item i=new Item();
        Book b=new Book();
        Electronics e=new Electronics();
        System.out.println(i.dis(99.4f));
        System.out.println(b.dis(99.4f));
        b.display("Sudahnva",2);
        System.out.println(e.dis(99.4f));
        e.display("yaswitha",2);
    }
}
    ///////////////////////////////////////////////////////////////////////////////////
class Item {
    String name;
    float price;
    Item(String name, float price) {
        this.name = name;
        this.price = price;
    }
    float dis() {
        return price; 
    }
}
class Book extends Item {
    Book(String name, float price) {
        super(name, price);
    }
    @Override
    float dis() {
        return price - (price * 0.1f); 
    }
    void display(int warranty) {
        System.out.println("Book Name: " + name);
        System.out.println("Price: $" + dis());
        System.out.println("Warranty (years): " + warranty);
    }
}
    
class Electronics extends Item {
    Electronics(String name, float price) {
        super(name, price);
    }
    @Override
    float dis() {
        return price - (price * 0.2f);
    }
    
    void display(int warranty) {
        System.out.println("Electronics Name: " + name);
        System.out.println("Price: $" + dis());
        System.out.println("Warranty (years): " + warranty);
    }
}
    
public class Test {
    public static void main(String[] args) {
        Item item = new Item("Generic Item", 99.4f);
        Book book = new Book("Sudhanva", 99.4f);
        Electronics electronics = new Electronics("Yaswitha", 99.4f);    
        System.out.printf("Original Price for %s: $%.2f%n", item.name, item.dis());
        System.out.printf("Discounted Price for Book: $%.2f%n", book.dis());
        book.display(2);
        System.out.printf("Discounted Price for Electronics: $%.2f%n", electronics.dis());
        electronics.display(2);
        }
    }
    ////////////////////////////////////////////////////////////////////
    */
    /* 
    class Item {
        float price;
    
        // Constructor for Item
        Item(float price) {
            this.price = price; // Original price with no discount
        }
    
        float getDiscountedPrice() {
            return price; // Original price
        }
    }
    
    class Book extends Item {
        // Constructor for Book
        Book(float price) {
            super(price * 0.9f); // 10% discount applied
        }
    
        void display(String name, int warranty) {
            System.out.println("Book Name: " + name);
            System.out.println("Warranty (years): " + warranty);
        }
    }
    
    class Electronics extends Item {
        // Constructor for Electronics
        Electronics(float price) {
            super(price * 0.8f); // 20% discount applied
        }
    
        void display(String name, int warranty) {
            System.out.println("Electronics Name: " + name);
            System.out.println("Warranty (years): " + warranty);
        }
    }
    
    public class Test {
        public static void main(String[] args) {
            Item item = new Item(99.4f);
            Book book = new Book(99.4f);
            Electronics electronics = new Electronics(99.4f);
            // Display original and discounted prices
            System.out.printf("Original Price: $%.2f%n", item.getDiscountedPrice());
            System.out.printf("Discounted Price for Book: $%.2f%n", book.getDiscountedPrice());
            book.display("Sudhanva", 2);
            System.out.printf("Discounted Price for Electronics: $%.2f%n", electronics.getDiscountedPrice());
            electronics.display("Yaswitha", 2);
        }
    }
    */
    /* 
    import java.util.*;
    class Test{
        public int person(int[] a){
            for(int i=0;i<a.length;i++){
                for(int j=i+1;j<a.length;j++){
                    if(a[i]<a[j]){
                        int temp=a[i];
                        a[i]=a[j];
                        a[j]=temp;
                    }
                }
            }
            
        }
        public static void main(String [] args){
            Scanner sc = new Scanner(System.in);
            int[] arr = new int[10];
            for(int i=0;i<5;i++){
                arr[i]=sc.nextInt();
            }
            Test t=new Test();
            int val=t.person(arr);
            System.out.println(val);
        }
    }*/
    /* 
    import java.util.*;
class Test{
    static int cnt=0;
    public int occurance(int[] arr,int key){
        int len = arr.length;
        for(int i=0;i<len;i++){
            if(arr[i]==key){
                cnt++;
            }
        }
        return cnt;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int N=sc.nextInt();
        int key = sc.nextInt();
        int[] arr = new int[N];
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }
        Test t = new Test();
        int count=t.occurance(arr,key);
        System.out.print(count);
    }
}
*/
/* 
import java.util.Arrays;
import java.util.*;
class Test{
    public void NonRepeated(int[] a,int n){
        Arrays.sort(a);
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(a[i]==a[j]){
                    
                }
            }
        }
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Test t = new Test();
        t.NonRepeated(arr,n);
    }
}
*/
/* 
import java.util.Arrays;
import java.util.*;
class Test{
    public void frequency(int[] a,int n,int[] fre){
        Arrays.sort(a);
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=i+1;j<n;j++){
                if(a[i]==a[j]){
                    count++;
                    fre[j]=0;
                }
            }
            if(fre[i]!=0){
                fre[i]=count;
            }
        }
        for(int i=0;i<n;i++){
            if(fre[i]!=0){
                System.out.format("%n%d occurs %d times",a[i],fre[i]);
            }
        }
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] fre = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            fre[i] = -1;
        }
        Test t = new Test();
        t.frequency(arr,n,fre);
    }
}
*/
/* 
import java.util.Arrays;
import java.util.*;
class Test{
    public void NonRepeated(int[] a,int n){
        Arrays.sort(a);
        for(int i=0;i<n;i++){
            static int cnt=0;
            for(int j=i+1;j<n;j++){
                if(a[i]==a[j]){
                    for(int k=j;k<n-1;k++){
                        a[k]=a[k+1];
                        cnt++;
                    }
                    n=n-cnt;
                    j=cnt-j;
                }
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Test t = new Test();
        t.NonRepeated(arr,n);
    }
}*/
/* 
import java.util.Arrays;
import java.util.Scanner;

class Test {
    public void NonRepeated(int[] a, int n) {
        Arrays.sort(a); 
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;
            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) {
                    isDuplicate = true;
                    for (int k = j; k < n - 1; k++) {
                        a[k] = a[k + 1];
                    }
                    n--; 
                    j--;
                }
            }
            if (!isDuplicate) {
                a[cnt++] = a[i];
            }
        }
        for (int i = 0; i < cnt; i++) {
            System.out.print(a[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Test t = new Test();
        t.NonRepeated(arr, n);
    }
}*/
// import java.util.*;
// class Test{
//     public void count(String str,String c){
//         static int count=0;
//         char k=c.charAt(0);
//         for(int i=0;i<str.length();i++){
//             if(str.charAt(i)==k){
//                 count++;
//             }
//             else if(count>0){
//                 System.out.println(count);
//             }
//             else{
//                 System.out.println(-1);
//             }
//         }
//     }
//     public static void main(String[]a){
//         Scanner sc = new Scanner(System.in);
//         String st = new String(sc.nextLine());
//         String ch = new String(sc.nextLine());
//         Test t = new Test();
//         t.count(st,ch);
//     }
// }
//import java.util.*;
// class Test{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         String s = sc.next();
//         String s1 = new String(s);
//         int parts = sc.nextInt();
//         int len=s1.length();
//         if (len%parts==0){
//             s1.substring(0,len/2);
//             System.out.println(s1);
//         }
//         else{
//             System.out.println("-1");
//         }
//     }
// }
/* 
class Vehicle{
    String make;
    String model;
    int year;
    public void start_engine(){
        System.out.println("Engine started");
    }
}
class Car extends Vehicle{
    int num_doors;
    Car(String make,String model,int year,int num_doors ){
        this.make=make;
        this.model=model;
        this.year=year;
        this.num_doors=num_doors;
    }
    public void start_engine(){
        System.out.println("Car engine started");
    }
    void show_vehicle_info(){
        System.out.print("Car Make: "+make+",");
        System.out.print(" Model: "+model+",");
        System.out.print(" Year: "+year+",");
        System.out.print(" Doors: " + num_doors + ",");
        System.out.print(" Engine: ");
        start_engine();
    }
}
class Truck extends Vehicle{
    float cargo_capacity;
    Truck(String make,String model,int year,float cargo_capacity){
        this.make=make;
        this.model=model;
        this.year=year;
        this.cargo_capacity=cargo_capacity;
    }
    public void start_engine(){
        System.out.println("Truck engine started");
    }
    void show_vehicle_info(){
       System.out.print("Truck Make: "+make+",");
        System.out.print(" Model: "+model+",");
        System.out.print(" Year: "+year+",");
        System.out.print(" Cargo Capacity: " +cargo_capacity+"tons"+ ",");
        System.out.print(" Engine: ");
        start_engine();
    }
}
class Test{
    public static void main(String[] args){
        Car c = new Car("Toyota","Camry",2020,4);
        Truck t = new Truck("Ford","F-150",2021,2.5f);
        c.show_vehicle_info();
        t.show_vehicle_info();
    }
}
*/
/* 
class Product{
    String name,sku;
    float price;
    String get_info(String name){
        return name;
    }
    float get_info(float price){
        return price;
    }
    void get_info(){}
}
class Clothing extends Product{
    String size;
    Clothing(String name,String sku,float price,String size){
        this.name=name;
        this.sku=sku;
        this.price=price;
        this.size=size;
    }
    void get_info(){
        System.out.println(name+price+sku+size);
    }
    public void show_product_info(){
        System.out.print("Clothing Name: "+name+", Price: "+"$"+price+", SKU: "+sku+", Size: "+size);
    }
}
class Electronics extends Product{
    int warranty_period;
    Electronics(String name,String sku,float price,int warranty_period){
        this.name=name;
        this.sku=sku;
        this.price=price;
        this.warranty_period=warranty_period;
    }
    void get_info(){
        System.out.println(name+price+sku+warranty_period);
    }
    public void show_product_info(){
        System.out.print("Electronics Name: "+name+", Price: "+"$"+price+", SKU: "+sku+", Warrenty: "+warranty_period);
    }
}
class Test{
    public static void main(String[] args){
    Clothing c = new Clothing("T-shirt", "TS123", 19.99f, "M");
    Electronics e = new Electronics("SmartPhone", "SP456", 699.99f,24);
    c.show_product_info();
    System.out.println();
    e.show_product_info();
    }
}
*/
/* 
interface Books{
    int price_B;
    String name_B;
}
interface Electronics{
    int price_E;
    int warrenty;
}
class Shopping implements Books,Electronics{
    int price_B;
    String name_B;
    int price_E;
    int warrenty;
    Shopping(int price_B,String name_B,int price_E,int warrenty){
        this.price_B=price_B;
        this.name_B=name_B;
        this.price_E=price_E;
        this.warrenty=warrenty;
        void displyBookDetails(){
            int dis=price_B-price_B*0.1f;
            System.out.println("Price of book after discount "+dis);
            System.out.println("Book author "+name_B);
        }
        void displayElectronicDetails(){
            int dis=price_E-price_E*0.2f;
            System.out.println("Price of electronic item after discount "+dis);
            System.out.println("Warranty period "+warrenty);
        }
    }
}
public class Test{
    public static void main(String[] args){
        Shopping s = new Shopping(100,"Bipinchandra",500,2);
        s.displyBookDetails();
        s.displayElectronicDetails();
    }
}*/
/* 
import java.util.*;
class Alphabet{
    void  isVowel(char s,int len){
        static int count_v=0;
        static int count_c=0;
        for(int i=0;i<len;i++){
            if(s.charAt(i)=='a'|| 'e'||'i'||'o'||'u'){
                count_v+=1;
            }
            else{
                count_c+=1;
            }
        }
        System.out.println("Vowels: "+count_v);
        System.out.println("Consonants: "+count_c);
    }
}
class Test{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next().toLowerCase();
        int len=s.length();
        Alphabet a = new Alphabet();
        a.isVowel(s,len);
        
    }
}*/
/* 
import java.util.*;
class Test{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder(sc.next());
        int len=sb.length();
        for(int i=0;i<=len;i++){
            for(int j=len;j>=0;j--){
                if(sb.charAt(i)==sb.charAt(j)){
                    System.out.println("Access granted");
                }
                else{
                    System.out.println("Access granted");
                }
            }
        }
    }
}*/
/* 
import java.util.*;
class Library{
    void isDuplicate(int[] arr){
        int flag=0;
        for(int i=0;i<5;i++){
            for(int j=i;j<5;j++){
                if(arr[i]==arr[j]){
                    flag=1;
                }
            }
        }
        if(flag==1){
            System.out.println("true");
        }
    }
}
class Test{
    public static void main(String[] args){
        Library lb = new Library();
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        lb.isDuplicate(arr);
    }
}*/
