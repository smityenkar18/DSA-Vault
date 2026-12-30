// When we use certain functionalities but we override certiain functionalities.
// Polymorphism : enables same method to perform different actions depending on the object calling it. 
// Two Types : Compile-Time-Polymorphism (Method Overloading)
//           : Run-Time-Polymorphism (Method Overriding)

/*
Method Overloading : Ability to have multiple methods in same class with same name and different parameters.
                    - (different parameters list ) number or types of parameters  
Method Overriding  : Ability of a sub-class to provide a implementation of a method already defined in its parent class.
                     - method in the child clas can have smae name and parameters as in the parent class,but child class provides its own implementation. 
*/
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

    @Override
    public void honk(){
        System.out.println("Give me way ! ");
    }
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


public class polymorphism {
    public static void main(String[] args) {
         Car car = new Car("MH14DN9722"); 
    // if we are creating object for car, it is also creating object for Vehicle.
        car.printNumberOfVehicle();
        car.honk();

        Bus bus = new Bus("MH14DN9723");
        bus.printNumberOfVehicle();
        bus.honk();
     
        // we can also create the object of the base class. 
    }
}
