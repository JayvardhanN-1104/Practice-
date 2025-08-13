package constructor;
class Vehical {
    String brand;
    int speed;
     public Vehical(){
        this.brand = "BMW";
        this.speed = 120;

    }
}
class Car extends Vehical{
    String fuelType;
    public Car (){
        this.fuelType = "Petrol";


    }
}
class ElectricCar extends Car {
    int batteryCapacity;
    String brandName;
    ElectricCar(){
        this.batteryCapacity=2500;
        System.out.println(batteryCapacity+" "+fuelType+" "+brand+" "+speed);

    }
    ElectricCar(String brandName){
        this.brandName=brandName;
        System.out.println(batteryCapacity+" "+fuelType+" "+brand+" "+speed+" "+brandName);

    }
}
public class constructorP1 {
    public static void main(String[] args) {
        ElectricCar e = new ElectricCar();
        ElectricCar r = new ElectricCar("mahindra");
    }
}
