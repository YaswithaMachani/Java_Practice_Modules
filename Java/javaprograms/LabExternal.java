/*
abstract class Product{
    String name;
    int price;
    String brand;
    Product(String name,int price,String brand){
        this.name=name;
        this.price=price;
        this.brand=brand;
    }
    abstract void display();
    abstract void CalculatePrice();
}
class Electronics extends Product{
    int warrentyPeriod;
    Electronics(String name,int price,String brand,int warrentyPeriod){
        super(name,price,brand);
        this.warrentyPeriod=warrentyPeriod;
    }
    void display(){
        System.out.println("Name: "+name+"\n"+"Price: "+price+"\n"+"Brand: "+brand);
        System.out.println("warrenty period :"+warrentyPeriod);
    }
    void CalculatePrice(){
        System.out.println(price-price*0.2f);
    }
}
class Clothing extends Product{
    String size;
    Clothing(String name,int price,String brand,String size){
        super(name,price,brand);
        this.size=size;
    }
    void display(){
        System.out.println("Name: "+name+"\n"+"Price: "+price+"\n"+"Brand: "+brand);
        System.out.println("Size: "+size);
    }
    void CalculatePrice(){
        System.out.println(price-price*0.18f);
    }
    
}
class Food extends Product{
    String Categorie;
    Food(String name,int price,String brand,String Categorie){
        super(name,price,brand);
        this.Categorie=Categorie;
    }
    void display(){
        System.out.println("Name: "+name+"\n"+"Price: "+price+"\n"+"Brand: "+brand);
        System.out.println("Categorie: "+Categorie);
    }
    void CalculatePrice(){
        System.out.println(price-price*0.1f);
    }
    
}
class LabExternal{
    public static void main(String[] args) {
        Electronics e = new Electronics("smartPhone",12000,"samsung",2);
        Clothing c = new Clothing("frock", 1200, "zudio", "M");
        Food f = new Food("Dosa",100, "pistahouse", "BreakFast");
        e.CalculatePrice();
        c.CalculatePrice();
        f.CalculatePrice();
        e.display();
        c.display();
        f.display();
    }
}


import java.util.*;
class AttendanceException extends Exception{
    AttendanceException(String message){
        super(message);
    }
}  
class LabExternal{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Attendance=sc.nextInt();
        try{
            if(Attendance<75){
                throw new AttendanceException("Not allowed");
            }
            else{
                System.out.println("Allowed");
            }
        }
        catch(AttendanceException e){
            System.out.println(e);
        }
    }
}


import java.util.*;
class Bank {
    Scanner sc = new Scanner(System.in);
    int balance=sc.nextInt();

    synchronized void withdraw(int amount) {
        if (balance < amount) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    synchronized void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
}

public class LabExternal {
    public static void main(String[] args) {
        Bank b = new Bank();
        Thread t1 = new Thread(() -> b.withdraw(1200));
        Thread t2 = new Thread(() -> b.deposit(500));
        t1.start();
        t2.start();
    }
}


import java.util.*;

class Student {
    int rollno;
    String name;
    double cgpa;

    // Constructor
    public Student(int rollno, String name, double cgpa) {
        this.rollno = rollno;
        this.name = name;
        this.cgpa = cgpa;
    }

    // Display method
    public void display() {
        System.out.println("Roll No: " + rollno + ", Name: " + name + ", CGPA: " + cgpa);
    }
}

public class LabExternal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking dynamic input for students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for student " + (i + 1) + ":");
            System.out.print("Roll No: ");
            int rollno = sc.nextInt();
            sc.nextLine(); // Consume newline
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("CGPA: ");
            double cgpa = sc.nextDouble();

            students.add(new Student(rollno, name, cgpa));
        }

        // Sorting students by CGPA in descending order
        students.sort((s1, s2) -> Double.compare(s2.cgpa, s1.cgpa));

        // Displaying sorted students
        System.out.println("\nStudents sorted based on CGPA:");
        for (Student s : students) {
            s.display();
        }

        // Finding and printing topper students
        double topCgpa = students.get(0).cgpa;
        System.out.println("\nTopper(s):");
        for (Student s : students) {
            if (s.cgpa == topCgpa) {
                s.display();
            } else {
                break; // Stop when CGPA decreases
            }
        }

        sc.close();
    }
}


import java.io.*;

class Studentinfo implements Serializable{
    String name;
    int rollno;
    String section;
    Studentinfo(String name,int rollno,String section){
        this.name=name;
        this.rollno=rollno;
        this.section=section;
    }
}
class LabExternal{
    public static void main(String[] args) {
        Studentinfo si=new Studentinfo("yaswitha", 100, "CSE");
        try{
            System.out.println("Serilization started");
            FileOutputStream fos=new FileOutputStream("student.ser");
            ObjectOutputStream oos=new ObjectOutputStream(fos);
            oos.writeObject(si);
            System.out.println("Serilization ended");
            System.out.println("DESerilization started");
            FileInputStream fis=new FileInputStream("student.ser");
            ObjectInputStream ois=new ObjectInputStream(fis);
            si=(Studentinfo)ois.readObject();
            System.out.println("DESerilization ended");
            oos.close();
            fos.close();
            fis.close();
            ois.close();
            System.out.println(si.name+si.rollno+si.section);
        }catch(Exception e){
            System.out.println(e);
        }
    }
}

import java.util.*;

class Employee implements Comparable<Employee> {
    int empId;
    String name, department;
    double salary;

    Employee(int empId, String name, String department, double salary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int compareTo(Employee e) {
        return this.empId - e.empId; // Ascending order
    }

    public void display() {
        System.out.println(empId + " " + name + " " + department + " " + salary);
    }
}

class SalaryComparator implements Comparator<Employee> {
    public int compare(Employee e1, Employee e2) {
        return Double.compare(e2.salary, e1.salary); // Descending order
    }
}

public class Base {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Employee> list = new ArrayList<>();
        
        System.out.print("Enter the number of employees: ");
        int n = scanner.nextInt();
        
        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for Employee " + (i + 1) + ":");
            System.out.print("Emp ID: ");
            int empId = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            System.out.print("Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Department: ");
            String department = scanner.nextLine();
            
            System.out.print("Salary: ");
            double salary = scanner.nextDouble();
            
            list.add(new Employee(empId, name, department, salary));
        }

        System.out.println("\nSorting by Employee ID (Ascending):");
        Collections.sort(list);
        for (Employee e : list) {
            e.display();
        }
        
        System.out.println("\nSorting by Salary (Descending):");
        Collections.sort(list, new SalaryComparator());
        for (Employee e : list) {
            e.display();
        }
        
        scanner.close();
    }
}


import java.util.*;
class LabExternal{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N=sc.nextInt();
        int arr[]=new int[N];
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }
        int C=sc.nextInt();
        int D=sc.nextInt();
        int sum=0;
        for(int j=0;j<arr.length;j++){
            sum+=arr[j];
        }
        int membership_c=C;
        for(int r:arr){
            if(r>D){
                membership_c+=r-D;
            }
        }
        if(membership_c<sum){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}
 
import java.util.*;
class LabExternal{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N=sc.nextInt();
        int arr[] =new int[N];
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }
        int largest=arr[0];
        int secondLargest=arr[0];
        for(int j=0;j<N;j++){
            if(arr[j]>largest){
                secondLargest=largest;
                largest=arr[j];
            }
            else if(secondLargest>arr[j]&&arr[j]!=0){
                secondLargest=arr[j];
            }
            if(arr[j]==arr[j+1]){
                int num=arr[j];
                System.out.println(num*2);
            }
        }
        System.out.println(largest+secondLargest);
    }
}
*/
/* 
import java.util.*;
class LabExter{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int N1=sc.nextInt();
        int arr1[]=new int[N1];
        for(int i=0;i<N1;i++){
            arr1[i]=sc.nextInt();
        }
        int N2=sc.nextInt();
        int arr2[]=new int[N2];
        for(int j=0;j<N2;j++){
            arr2[j]=sc.nextInt();
        }
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        int sum=sc.nextInt();
        int n=10;
        while(n<=10){
            for(int k=0;k<N1;k++){
                for(int l=0;l<N2;l++){
                    if(arr1[k]+arr2[l]==sum){
                        System.out.println(k+" "+l);
                    }
                    else if(arr1[k]+arr2[l]!=sum){
                        sum-=n;
                        if(arr1[k]+arr2[l]==sum){
                            System.out.println(k+" "+l);
                        }
                    }
                }
            }
            n--;
        }
    }
}*/
/* 
import java.util.*;
public class LabExternal{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String[]input=sc.nextLine().split(",");
        char[] a1=input[0].toCharArray();
        char[] a2=input[1].toCharArray();
        Arrays.sort(a1);
        Arrays.sort(a2);
        if(a1.equals(a2)){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }
}*/
import java.util.*;
class LabExternal{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=5;
        int b=8;
        if(a++>5&++b>8){
            System.out.println(a+" "+b);
        }
        else{
            System.out.println(b+" "+a);
        }
    }
}
