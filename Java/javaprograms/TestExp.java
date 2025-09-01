/*xample 1: Basic Array of Objects
Let's create a simple class called Person and then create an array of Person objects.

Step 1: Define the Person Class
java
Copy code
class Person {
    String name;
    int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display person's information
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}
Step 2: Create an Array of Person Objects
java
Copy code
public class Main {
    public static void main(String[] args) {
        // Create an array of Person objects
        Person[] people = new Person[3];

        // Initialize the objects
        people[0] = new Person("Alice", 30);
        people[1] = new Person("Bob", 25);
        people[2] = new Person("Charlie", 35);

        // Display the information of each person
        for (Person person : people) {
            person.displayInfo();
        }
    }
}
Output:
yaml
Copy code
Name: Alice, Age: 30
Name: Bob, Age: 25
Name: Charlie, Age: 35
Example 2: Array of Objects with User Input
In this example, we'll modify the previous example to take user input for creating the Person objects.

java
Copy code
import java.util.Scanner;

class Person {
    String name;
    int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display person's information
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of people: ");
        int numOfPeople = scanner.nextInt();
        scanner.nextLine(); // Consume the newline

        // Create an array of Person objects
        Person[] people = new Person[numOfPeople];

        // Initialize the objects using user input
        for (int i = 0; i < numOfPeople; i++) {
            System.out.print("Enter name for person " + (i + 1) + ": ");
            String name = scanner.nextLine();
            System.out.print("Enter age for person " + (i + 1) + ": ");
            int age = scanner.nextInt();
            scanner.nextLine(); // Consume the newline
            people[i] = new Person(name, age);
        }

        // Display the information of each person
        System.out.println("\nPeople Information:");
        for (Person person : people) {
            person.displayInfo();
        }

        scanner.close();
    }
}
Sample Output:
yaml
Copy code
Enter the number of people: 2
Enter name for person 1: Alice
Enter age for person 1: 30
Enter name for person 2: Bob
Enter age for person 2: 25

People Information:
Name: Alice, Age: 30
Name: Bob, Age: 25
Example 3: Array of Objects with Methods
In this example, we’ll extend the functionality by adding a method to calculate the average age of the people in the array.

java
Copy code
class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class Main {
    public static void main(String[] args) {
        Person[] people = new Person[3];

        // Initializing the array of Person objects
        people[0] = new Person("Alice", 30);
        people[1] = new Person("Bob", 25);
        people[2] = new Person("Charlie", 35);

        // Display information and calculate average age
        int totalAge = 0;
        for (Person person : people) {
            person.displayInfo();
            totalAge += person.age;
        }
        double averageAge = (double) totalAge / people.length;
        System.out.println("Average Age: " + averageAge);
    }
}
Output:
yaml
Copy code
Name: Alice, Age: 30
Name: Bob, Age: 25
Name: Charlie, Age: 35
Average Age: 30.0
Summary
Array of Objects: You can store multiple instances of a class in an array.
Initialization: You can initialize the array either statically or dynamically (e.g., via user input).
Methods: You can create methods in the class to handle object behavior and perform calculations.
These examples illustrate how to work with arrays of objects in Java. You can build upon these concepts for more complex data structures and functionalities as you progress in your studies!
*/




// import java.util.*;
// class Employee{
//     int id,salary;
//     String name;
//     Employee(int id,int salary,String name){
//         this.id=id;
//         this.salary=salary;
//         this.name=name;
//     }
//     void displayInfo(){
//         System.out.println(name);
//     }
// }
// class TestExp{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         int size=sc.nextInt();
//         int[] a=new int[size];
//         int id,salary;
//         String name;
//         Employee[] emp=new Employee[size];
//         for(int i=1;i<=size;i++){
//             System.out.print("Enter the details of employee:"+i);
//             id=sc.nextInt();
//             salary=sc.nextInt();
//             name=sc.next();
//             emp[i]=new Employee(id,salary,name);
//         }
//         int maxSal=0;
//         for(Employee p:emp){
//             if(p.salary>maxSal){
//                 maxSal=p.salary;
//                 System.out.println(p.name);
//             }
//         }
//     }
// }
// Sample Test Case - 1
// input = hello
// 2
// output = 
// llohe


// Sample Test Case-2

// input = good
// 3
// output = dgoo

import java.util.*;
class TestExp{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int n=sc.nextInt();
        
    }
}