abstract class Vehicle{
    String make;
    String model;
    int price;
    Vehicle(String make,String model,int price){
        this.make=make;
        this.model=model;
        this.price=price;
    }
    abstract void StartEngine();
}
class Car extends Vehicle{
    Car(String make,String model,int price){
        super(make,model,price);
    }
    void StartEngine(){
        System.out.println("car is runnng");
        System.out.println(make+model+price);
    }
}
class AbtractionExp{
    public static void main(String[] args) {
        Vehicle car = new Car("FY-200", "toyota", 1000000);
        car.StartEngine();
    }
}
