import java.util.*;
class Shape
{
    double calculateArea()
    {
        return 0.0;
    }
}
class Circle extends Shape
{
    double r;
    Circle(double r)
    {
        this.r=r;
    }
    double calculateArea(double r){
        double area=(3.14f)*r*r;
        return area;
    }
}
class Rectangle extends Shape{
    double l;
    double b;
    Rectangle(double l,double b){
        this.l=l;
        this.b=b;
    }
    double calculateArea(double l,double r){
        double area=l*b;
        return area;
    }
}
class Triangle extends Shape{
    float b;
    float h;
    Triangle(float b,float h){
        this.b=b;
        this.h=h;
    }
    float calculateArea(float b,float h){
        float area=(0.5f)*b*h;
        return area;
    }
}
class FDS{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        double rad = s.nextDouble();
        Circle c = new Circle(rad);
        System.out.println("Area of circle"+c.calculateArea(rad));
        double len=s.nextDouble();
        double bed=s.nextDouble();
        Rectangle r=new Rectangle(len,bed);
        System.out.println("Area of Rectangle"+r.calculateArea(len,bed));
        float base=s.nextFloat();
        float height=s.nextFloat();
        Triangle t=new Triangle(base,height);
        System.out.println("Area of Triabgle"+t.calculateArea(base,height));
    }
}