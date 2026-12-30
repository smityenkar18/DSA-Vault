// Inheritance - allows class to inherit properties and behaviours from another class.
// There is a same implementation of any function we use inheritance
// in honk() same functionality in both classes

// so what we will do ? -> we will resuse the functionalities of different vehicles.
// create a class Vehicle and write honk() in that.
// we will inherit all the functionalities of Vehicle class.

/*Inorder to Access the Base class from the Derived class we need to use the 
keyword Super. */

class Vehicle{                                          // BASE CLASS

    String numberOfVehicle;
    public Vehicle(String numberOfVehicle){
        this.numberOfVehicle = numberOfVehicle;
    }
    public void honk(){
        System.out.println("Honking !!! ");
    }

    public void printNumberOfVehicle(){
        System.out.println(numberOfVehicle);
    }
}
class Car extends Vehicle{                           // DERIVED CLASS
    //private String numberOfCar;

    public Car(String numberOfCar){
       // this.numberOfCar = numberofCar;
       super(numberOfCar);

    }

    // public void  printCarNumber(){
    //     System.out.println(numberOfCar);
    // }

    // public void honk(){
    //     System.out.println("Honking !!! ");
    // }
}

class Bus extends Vehicle{                          // DERIVED CLASS
    //private String numberOfBus;

    public Bus(String numberofBus){
        //this.numberOfBus = numberofBus;
        super(numberofBus);

    }

    // public void  printBusNumber(){
    //     System.out.println(numberOfBus);
    // }

    // public void honk(){
    //     System.out.println("Honking !!! ");
    // }
}

public class Inheritance {
    public static void main(String[] args) {
        
        Car car = new Car("MH14DN9722"); 
    // if we are creating object for car, it is also creating object for Vehicle.
        car.printNumberOfVehicle();
        car.honk();

        Bus bus = new Bus("MH14DN9723");
        bus.printNumberOfVehicle();
        bus.honk();
        
    }
}
