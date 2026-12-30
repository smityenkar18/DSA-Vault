// by default the methofs are abstract in an interface
// we cannot instantiate an interface. 
/// but methods can be static 
// Interface are set of rules 
// we can implement multiple interfaces. 

/* Abstraction can also be achieved using Interfaces 
Interface is a completely abstract type . cannot be instantiated

*/

interface Animal{
    void bark();
    default void sleep(){                           // default behaviour
        System.out.println("Sleeping..!");
    }

    // static void sleep(){                           // default behaviour
    //     System.out.println("Sleeping..!");
    // }
}
interface Pet{
  void OwnerName();
}
class Dog implements Animal , Pet{
    public void bark(){
        System.out.println("Bark !!!");
    }

    public void OwnerName(){
      System.out.println("Smit ");
    }

    @Override                     // this would be override
    public void sleep(){
        System.out.println("Dog is Sleeping");
    }
}

class Cat implements Animal{
    public void bark(){
        System.out.println("Meoww !");
    }
}
public class Interface {
    public static void main(String[] args) {
        // Animal.sleep();                 if any static method present.

        Dog dog = new Dog();
        dog.bark();
        dog.sleep();   // default implementation is executed.
        dog.OwnerName();

        Cat cat = new Cat();
        cat.bark();
        cat.sleep();
    }
}
