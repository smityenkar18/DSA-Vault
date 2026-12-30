/* Abstraction : cannot create object of a Abstract class 

abstract methods - methods without a body (intended to be implmented by a subclass - subclass provides its own implementation of the method)
regular methodds - methods with a body
- it cannot be instantiated. 

Abstraction : hiding the implemenataion details and exposing only the essential features
*/

abstract class BankAccount{                           // BASE CLASS
   double balance;
    // methods which are not implemented
    abstract void addMoney(double amount);
    abstract void canUserWithDrawMoney(double amount);

    // it cant be like any abstract method cannot have any method implmentation
    // it can have

    void updateBalance( double _balance){
        balance = _balance;
    }
    // but no one can use this method ,because its in the abstract class
    // only dervied classes can use it. 

    public double getBalance(){
        return balance;
    }
}

class SavingsAccount extends BankAccount{               // DERIEVED CLASS

    // method implementations
    public void addMoney(double amount){
        super.updateBalance(super.getBalance()+ amount);
    }
    public void canUserWithDrawMoney(double amount){
       if(amount <= super.getBalance()){
        System.out.println("User can");
       }
       else{
        System.out.println("User cannot");
       }
    }
}

class CurrentsAccount extends BankAccount{               // DERIEVED CLASS

    // method implementations
    double minimumLimit = 1000;
    public void addMoney(double amount){
        super.updateBalance(super.getBalance()+ amount);
    }
    public void canUserWithDrawMoney(double amount){
       if(super.getBalance()-amount >= minimumLimit){
        System.out.println("User can");
       }
       else{
        System.out.println("User cannot");
       }
    }
}

public class Abstraction {
    public static void main(String[] args) {
        // BankAccount ba = new BankAccount();  this cannot be done.


    }
}
