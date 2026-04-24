/*
Abstraction means hiding implementation details and showing only essential features 

Abstract class 
Interfaces

Abstract class:
Cannot be installized 
can have abstract method (no body)
can have normal method to 

*/
// abstract class shape{
//     abstract void draw();
//     void info(){
//          System.out.println("This is a shape");

//     }
// }
// class circle extends shape{
//     void draw(){
//         System.out.println("Drawing a circle");

//     }
// }
// public class abstraction{
//     public static void main(String[] args){
//         shape s = new circle();
//         s.draw();
//         s.info();
//     }
// }

// abstract class vehicle{
//     abstract void run();//no body
//     void info(){
//         System.out.println("Vehicle starts");
//     }
// }
// class bike extends vehicle{
//     void run(){
//         System.out.println("The bike is running");
//     }
// }
// public class abstraction{
//     public static void main(String[] args){
//         vehicle v = new bike();
//         v.run();
//         v.info();
//     }
// }
//Abstract can have constructors , normal method, variables,
//Static method .

// abstract class payment{
//     abstract void pay(double amount);
//     void receipt(){
//         System.out.println("Payment sucessful ");
//     }
// }
// class creditcard extends payment{
//     @Override
//     void pay(double amount){
//         System.out.println("Payment is sucessful on payment of Rupees");
//     }
// }
// class UPI extends payment{
//     @Override
//     void pay(double payment){ 
//     System.out.println("Payment sucessful");
//     }
// }
// public class abstraction{
//     public static void main(String[] args){
//         payment p1 = new creditcard();
//         payment p2 = new UPI();
//         p1.pay(2000);
//         p2.pay(3000);
        


//     }

// }





//Advance abstraction:
// abstract class animal{
//     abstract void bark();

// }
// class dog extends animal{
//     @Override
//     void bark(){
//         System.out.println("The dog is barking:......");
//     }
// }
// public class abstraction{
//     public static void main(String[] args){
//         animal a = new dog();
//         a.bark();
//     }
// }
class vehicle{
    void start(){
        System.out.println("The dog is barking");
    }
}
class car extends vehicle{
    @Override
    void start(){
        System.out.println("Th e breakes are applied and the vehicle stopes.");
    }
}
class bike extends vehicle{
    @Override
    void start(){
        System.out.println("The horn is blowing");
    }
}
public class abstraction{
    public static void main(String[] args){
        vehicle v1 = new car();
        vehicle v2 = new bike();
        v1.start();
        v2.start();
    }
}