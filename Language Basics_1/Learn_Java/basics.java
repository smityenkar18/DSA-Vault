import java.util.Scanner;
public class basics {
    public static void main(String[] args) {

        /*
        Data Type-
        byte : -128 to 126
        1 byte = 8 bits
        byte num = 100;
        
        num : -32,768 to 32,767
        short num1 = 100;

        int : -2^31 to 2^31 - 1
        float : +/- 3.40282347E+38F (6-7 significant decimal digits)
        32 bits

        double : +/- 1.79769313486231570E+308 (15 significant decimal digits)
        64 bits

        char : 0 to 65,535 (unsigned)
        16 bits
        char ch = 'a';

        boolean : true or false

        operators : +,-,/,*,%
        % -> gives remainder of the division

        unary operators : ++, --, +, -, ~, !

        &&, ||, ! -> logical operators

        ternary operator : (condition) ? if true : if false

        Strings:
        String name = "Smit";
        String lastname = "Yenkar";
        String fullname = name + " " + lastname;  // string concatenation
        
        Strings are immutable in Java. Once created, their values cannot be changed.
        
        Input in java : import java.util.Scanner;


        */
        System.out.println("Hello World Smit !");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(num);

        /*
        Type Casting : 
        int x = 10;
        double y = x; // implicit type casting (widening conversion)

        explicit type casting (narrowing conversion)
        double a = 10.5;
        int b = (int) a; // explicit type casting   


        FINAL keyword:
        final int x = 10; // x cannot be changed after initialization

        Arrays:
        int[] arr = new int[500]; // array declaration in java , what is the size here is 500
    
        arr[0] = 1;
        arr[1] = 2;
        arr[3] = 4;

        System.out.println(arr[0]);

        * RunTime error : if we are accessing ,memory location which is not present.
        
        2-D array: 
        int[][] arr = new int[3][4]; 3 rows 4 columns
        int[][] arr = {{1,2,3,4},{4,5,6,7},{7,8,9,10}}; // 3 rows 4 columns
        
        int[] zeroIndex = arr[0]; // access {1,2,3,4}
        System.out.println(zeroIndex[2]); // access 3

        we can print it directly also
        System.out.println(arr[0][2]); // access 3
        
        */

        int age = sc.nextInt(); 
        if(age >= 18){
           System.out.println("Adult");
        } else{
            System.out.println("Teen");
        }
        

        //Marks

        int marks = sc.nextInt();
        if(marks >=90){
            System.out.println("Grade A");
        } else{
            if(marks >=70){
                System.out.println("Grade B");
            } else{
                if(marks >=50){
                    System.out.println("Grade C");
                } else{
                    if(marks >=35){
                        System.out.println("Grade D");
                    } else{
                        System.out.println("Fail");
                    }
                }
            }
        }
        // very clumsy so we use else-if



        // Array and Loops
        int size = sc.nextInt();
        int[] arr = new int[size];
        
        for(int i=0; i<size-1;i++){
            arr[i] = sc.nextInt();      // input in array

        }

        // print the array
        for(int i=0; i<size-1; i++){
            System.out.println(arr[i]);
        }
        
        sc.close(); // for closing the scanner object and freeing up resources
        
        // Fo-each Loop
        for(int num1 : arr){
            System.out.println(num1 + " ");  // goes to each array element.
        }

        // Do-while Loop 

        int num2;
        do { 
            num2 = sc.nextInt();
            if(num2 == 10){
                break;
            }
            System.out.println(num2);
        } while (num2 != 10);        // taking input till num2 is not 10 
        sc.close();


        // Try-Catch
        try {
            int number1 = 10;
            int number2 = 0;
            int number3 = number1/number2;
            System.out.println(number3);

        } catch (Exception ex) {
           System.out.println(ex);
        }
        finally{
            System.out.println("done");   // executes if exception exist or not.
        }

    }
}
