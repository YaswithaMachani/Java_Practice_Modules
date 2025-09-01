// Base class
class Shape {
    protected String name; // Protected access modifier allows access in subclasses

    // Constructor
    Shape(String name) {
        this.name = name; // 'this' refers to the current object's name
    }

    // Method to calculate area (to be overridden)
    public double area() {
        return 0; // Default area
    }

    // Overloaded method to display shape details
    public void display() {
        System.out.println("Shape: " + name);
    }

    // Overloaded method to display shape details with area
    public void display(boolean showArea) {
        System.out.println("Shape: " + name);
        if (showArea) {
            System.out.println("Area: " + area());
        }
    }
}
// Subclass for Circle
class Circle extends Shape {
    private double radius; // Private access modifier

    // Constructor
    Circle(String name, double radius) {
        super(name); // Calls the constructor of Shape
        this.radius = radius; // 'this' refers to the current object's radius
    }

    // Overriding the area method
    @Override
    public double area() {
        return Math.PI * radius * radius; // Area calculation for a circle
    }

    // Overriding display method to include radius
    @Override
    public void display() {
        super.display(); // Calls the display method from Shape
        System.out.println("Radius: " + radius);
    }
}

// Subclass for Rectangle
class Rectangle extends Shape {
    private double length; // Private access modifier
    private double width; // Private access modifier

    // Constructor
    Rectangle(String name, double length, double width) {
        super(name); // Calls the constructor of Shape
        this.length = length; // 'this' refers to the current object's length
        this.width = width; // 'this' refers to the current object's width
    }

    // Overriding the area method
    @Override
    public double area() {
        return length * width; // Area calculation for a rectangle
    }

    // Overriding display method to include dimensions
    @Override
    public void display() {
        super.display(); // Calls the display method from Shape
        System.out.println("Length: " + length + ", Width: " + width);
    }
}

// Test class
public class TestShapes {
    public static void main(String[] args) {
        Shape circle = new Circle("My Circle", 5.0);
        Shape rectangle = new Rectangle("My Rectangle", 4.0, 6.0);

        // Display shapes without area
        circle.display();
        rectangle.display();

        // Display shapes with area
        circle.display(true);
        rectangle.display(true);
    }
}
