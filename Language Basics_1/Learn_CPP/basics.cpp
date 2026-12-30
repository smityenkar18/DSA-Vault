//#include<iostream>
#include<bits/stdc++.h>
/* #include<bits/stdc++.h> has all the libraries */
using namespace std;

int main(){

    // int numInt = 10.7; 
    // int range1 = INT_MIN;
    // int range2 =  INT_MAX;

    // cout<<"Hello World"<<endl;
    // cout<<"Range of CPP: "<<range1<<" to "<< range2<<endl;

    // Till 10^9 -> use int, 10^12 -> use long , 
    // 10^18 -> use long long, 10^38 -> use float (store upto 7 decimal spaces), 
    // 10^308 -> use double (use upto 15 decimal spaces), 10^4932 -> use long double.
    // char ch = 'a' any 256 characters
    // for a name to be stored we dont have any type we need to use a class called String.
    
    // long numLong = 1000000000; // 10^9 , numbers till 10^12 use long.
    
    // int bdate;
    // cin>>bdate;
    // cout<<bdate<<endl;
    // cout<<numInt<<endl; 
    
    // string num;
    // cin>>num;
    // cout<<num<<endl;

    // string str1;
    // getline(cin,str1);   // cin takes the entire string and puts into str1.
    // cout<<str1<<endl;

    //  Que: Given an integrr , print "adult" if age>=18, or print "Teen"
    // int age;
    // cin>>age;

    // if(age>=18){
    //     cout<<"adult"<<endl;
    // }
    // else if(age<18 && age>=10){
    //     cout<<"Teen"<<endl;
    // }
    // else{
    //     cout<<"Child"<<endl;
    // }

    // Que: Nested if else
    // given three integers a,b,c prrint which of these integers is the largest.

    // int a,b,c;
    // cin>>a>>b>>c;
    // if(a>=b){
    //     if(a>=c){
    //         cout<<"A is the largest"<<endl;
    //     }        
    //     else{
    //         cout<<"C is the largest"<<endl;
    //     }
    // }  
    
    // else if(b>=c){
    //     cout<<"B is the Largest"<<endl;
    // }
    // else{
    //     cout<<"C is the largest"<<endl;
    // }

    // SWITCH CASE
    // int day;
    // cin >> day;
    // switch(day){
    //     case 1:
    //         cout<<"Monday"<<endl;
    //         break;
    //     case 2:
    //         cout<<"Tuesday"<<endl;
    //         break;
    //     case 3:
    //         cout<<"Wednesday"<<endl;
    //         break;
    //     case 4:
    //         cout<<"Thursday"<<endl;
    //         break;
    //     case 5:
    //         cout<<"Friday"<<endl;
    //         break;
    //     case 6:
    //         cout<<"Saturday"<<endl;
    //         break;
    //     case 7:
    //         cout<<"Sunday"<<endl;
    //         break;
    //     default:
    //         cout<<"Invalid day"<<endl;
    // }

    // FOR LOOP
     int number;
    // initialzer, break (valid break statement), increment/decrement 
    for(int i = 1; i<=2; i++){
        cin >> number;
        cout << number  << endl; 
    }

    for(int i = 10; i>=1; i--){
        
        cout << i << endl; // reverse order
    }

    for(int i = 10; i>=1; i = i-2){
        
        cout << i << endl; // reverse order , only even numbers
    }

    for(int i = 5; i<=100; i = i + 5){
        
        cout << i << endl; // multiple of 5 
    }

    //While Loop
    int i = 5;
    while(i<=100){
        cout << i << endl;
        i = i+5;
    }

    // do while 
    int j = 60;
    do{
        cout<< j << endl;
        i = j+5;
    }while(j<=100);



    // Arrays

    int numArray[5] = {10,20,30,40,50}; 
    cout<<numArray[0]<<endl;            // prints 10 

    for(int i = 0; i<=4; i++){
        cout<<numArray[i]<<endl;
    }

    // arrays last element is size - 1, 
    // numArray[size - 1]

    //STRING

    string str = "HelloWorld";
    cout << str;
    // last element in string is null element.
    cout<<str.size()<<endl; 

    int length = str.size(); 
    for(int i=0;i<=length -1; i++){
       cout << str[i] << endl; 
    }

    void printMessage();


    // que: input 2 numbers and print the sum of numbers  individually.

    int TwoNumbersAndPrintAddOfThem(); // input 4 5 2 1 , first take 4 5, then 2 1. run the function two times.
    int TwoNumbersAndPrintAddOfThem();

    int res = sumOfTwoNumbers(4,5); // function call
    cout << res << endl;


    int nums = 5;
    explainPassByValue(nums);
    cout << nums << endl;               // return 5 (pass copy of the value)

    explainPassByReference(nums);       // by reference  (giving the address)
    
    // for a array we use * not & because array is already a pointer. 
    return 0;
  
}


// main function is the entry point.p

void explainPassByReference(int &x){
    x = x +10;
}

void explainPassByValue(int x){
    x = x +10;
}

// parameterized function 
int sumOfTwoNumbers(int num1, int num2){
    int res = num1+num2;// not necessary both must be same data type can be anything
    return res;
}
int TwoNumbersAndPrintAddOfThem(){
    int a,b;
    cin>>a>>b;
    cout<<a+b<<endl;
    return 0;
}

void printMessage(){
    // void wont return anything.
    cout << "I am a print function"<< endl;
}

/* Input to be given in the input.txt 
09 99 its amazing 19

for 3 numbers : 60 56 78
SWITCH CASE : 1 2
*/