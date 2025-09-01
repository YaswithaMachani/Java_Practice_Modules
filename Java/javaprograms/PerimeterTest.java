class Shape {
    protected String name; // Protected access modifier

    // Constructor
    Shape(String name) {
        this.name = name; // 'this' refers to the current object's name
    }

    // Method to calculate area (to be overridden)
    public double area() {
        return 0; // Default area
    }

    // Method to calculate perimeter (to be overridden)
    public double perimeter() {
        return 0; // Default perimeter
    }

    // Method to display shape details
    public void display() {
        System.out.println("Shape: " + name);
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
    }
}

class Triangle extends Shape {
    private double side1, side2, side3; // Private access modifiers

    // Constructor
    Triangle(String name, double side1, double side2, double side3) {
        super(name); // Calls the constructor of Shape
        this.side1 = side1; // 'this' refers to the current object's side1
        this.side2 = side2; // 'this' refers to the current object's side2
        this.side3 = side3; // 'this' refers to the current object's side3
    }

    // Overriding area method using Heron's formula
    @Override
    public double area() {
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    // Overriding perimeter method
    @Override
    public double perimeter() {
        return side1 + side2 + side3; // Sum of the sides
    }
}

class Rectangle extends Shape {
    private double length, width; // Private access modifiers

    // Constructor
    Rectangle(String name, double length, double width) {
        super(name); // Calls the constructor of Shape
        this.length = length; // 'this' refers to the current object's length
        this.width = width; // 'this' refers to the current object's width
    }

    // Overriding area method
    @Override
    public double area() {
        return length * width; // Area calculation for a rectangle
    }

    // Overriding perimeter method
    @Override
    public double perimeter() {
        return 2 * (length + width); // Perimeter calculation for a rectangle
    }
}

// Test class
public class PerimeterTest {
    public static void main(String[] args) {
        Triangle triangle = new Triangle("My Triangle", 3, 4, 5);
        Rectangle rectangle = new Rectangle("My Rectangle", 4, 6);

        // Display shape details
        triangle.display();
        System.out.println();
        rectangle.display();
    }
}

