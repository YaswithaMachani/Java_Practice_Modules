/* 
import java.util.*;
class Student{
    String name;
    int rollno;
    int cgpa;
    Student(String name,int rollno,int cgpa){
        this.name=name;
        this.rollno=rollno;
        this.cgpa=cgpa;
    }
    void details(){
        System.out.println("Name: "+name+"\n"+"RollNO: "+rollno+"\n"+"CGPA: "+cgpa);
    }
}
class Base{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the no of students");
        int n = sc.nextInt();
        List<Student>students=new ArrayList<>();
        System.out.println("Enter the details of student");
        for(int i=0;i<n;i++){
            System.out.println("Enter the details of student"+(i+1));
            System.out.println("Enter name");
            String studentname=sc.next();
            System.out.println("Enter rollno");
            int roll=sc.nextInt();
            System.out.println("Enter cgpa");
            int cgpa=sc.nextInt();

            students.add(new Student(studentname, roll, cgpa));
        }
        students.sort((s1,s2)->Integer.compare(s2.cgpa,s1.cgpa));
        System.out.println("Details of student sorted in ascendeing order based on cgpa");
        for(Student s:students){
            s.details();
        }
        System.out.println("Topper(s) of the class:");
        int topper=students.get(0).cgpa;
        for(Student s:students){
            if(topper==s.cgpa){
                s.details();
            }
            else{
                break;
            }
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
*/
import java.util.*;
class Base{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list=new ArrayList<>();
        System.out.println("Enter the no of elements");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            list.add(i);
        }
        Iterator<Integer>itr=list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        HashMap<Integer,String>hmap=new HashMap<>();
        System.out.println("Enter the no of elements");
        int n1 = sc.nextInt();
        String arr[]=new String[n1];
        for(int j=0;j<n1;j++){
            arr[j]=sc.next();
            hmap.put(j+1,arr[j]);
        }
        hmap.forEach((key,value)->System.out.println(key+" : "+value));
    }
}