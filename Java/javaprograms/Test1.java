/*class Animal {
    String name;
    Animal(String name){
        this.name=name;
    }
    public void display(){
        System.out.println(name);
    }
    public void greeting(String name){
        System.out.println("hi! "+name);
    }
}
class Dog extends Animal{
    int age;
    String color;
    Dog(String name,int age){
        super(name);
        this.age=age;
    }
    @Override
    public void display(){
        super.display();
        System.out.println(age);
    }
    public void greeting(String name_dog,String info){
        System.out.println("hey!! "+name_dog+" "+info);
    }
}
class Cat extends Animal{
    int age;
    private String color;
    Cat(String name,int age,String color){
        super(name);
        this.age=age;
        this.color=color;
    }
    @Override
    public void display(){
        super.display();
        System.out.println(age+" "+color);
    }
}
public class Test1{
    public static void main(String[] args) {
        Dog d=new Dog("Husky", 5);
        d.display();
        d.greeting("hello","this is husky");
        Cat c=new Cat("whiskers", 7, "orange");
        c.display();
    }
}
*/
/*import java.util.*;
class Test1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int len=s.length();
        for(int i=0;i<len;i++){
            for(int j=len;j>0;j--){
                if(s.charAt(i)==s.charAt(j)){
                    System.out.println("Access granted");
                }
                else{
                    System.out.println("Access denied");
                }
            }
        }
    }
}
*/
/* 
import java.util.*;
class Test1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        StringTokenizer st = new StringTokenizer(s);
        int count=0;
        while(st.hasMoreTokens()){
            int len=st.nextToken().length();
            count++;
        }
        for(int i=0;i<count;i++){
            
        }
    }
}
*/


import java.util.*;
class Test{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = new String();
        String[] arr = s.split(" ");
        Stack <String> st = new Stack();
        for(int i=0;i<arr.length;i++){
            st.push((isAlphabet(arr[i])));
        }
        for(int j=arr.length-1;j>=0;j--){
            System.out.print(st.pop()+" ");
        }
    }
}