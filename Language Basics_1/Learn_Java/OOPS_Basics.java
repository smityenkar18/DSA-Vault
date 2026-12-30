// in java , casses can have multiple constructors, a concept known
// as Constructor Overloading.
// this allows the class to have different constructors with varying parameters.

class Test{

    int age;
    private double balance;   // made private 
    String accountType;

    public void assignAge(int num){
        age = num;
    }
    public void printTest(){
        System.out.println("Hello");
    }

    // CONSTRUCTOR
    public Test(){
        System.out.println("Test Constructor called (default constuctor) !");
        balance = 100.0;

        // use : by default to start with something. 
    }

    // PARAMETERIZED CONSTRUCTOR
    public Test(double _balance, String _accountType){
        balance = _balance;
        accountType = _accountType;
    }

    public void printHello(){
        System.out.println("Hello");
        System.out.println(balance);
    }

    // Getters and Setters - Encapsulation 

    public void setBalance(double balance){
        this.balance = balance;
    }

    public double getBalance(){
        // logic: if he is a bank employee . then can check the balance. 
        // this is encapsulation. 
        return balance;
    }
}
/*class Test{
    public static void printTest(){
        System.out.println("Hello");
    }
}
    */
// if we have static method we dont not have to create objects , 
// we can directly access 
// if printTest was not declared static then we can access the it form the main
// then we need to create object 

public class OOPS_Basics {

    private static int print(){
        System.out.println("print called , private to OOPS_Basics class ");

        return 10;
    }
    public static void main(String[] args) {
        //Test.printTest();
        Test test = new Test();
        test.printTest();

        Test test1 = new Test();
        test1.assignAge(10);   
        System.out.println(test1.age);  // prints 10

        Test test2 = new Test();
        test2.assignAge(19);  
        System.out.println(test2.age); // prints 19 
        
        /*  different instances created of the Test class 
        (test1 is different from test2)
        
        work on one instance doesnt distrub work on another instance, so 
        thats the reason objects are important. 

        */

        System.out.println(print());
        test.printHello();
        Test tests = new Test(100,"Savings"); // parameterized constructor info


        /*  Encapsulation 
        if we do tests.balance = 0.0, then this is compromised. 
        so to keep it safe we made it private.
        here comes the use of Getters and Setters. 

        doesnt allow to directly modify aything. 

        Encapsulation - means bundling the data (variables) and methods 
                        (functions) into a single unit called class. 
                      - Restricting direct access to data from outside class.
        */
       tests.setBalance(900);
       test1.setBalance(1000);
    }
}

/* 
Access Specifiers : 
public -> everywhere
private -> current class
protected -> current package and all other sub packages 

by default -> package private (if not mentioned anything )
*/
