/*
Inheritance:Inheritance is the mechanism in which one class aquires the 
method and properities of another class

*/

// class animal{//Animal is parent
//     void eat(){
//         System.out.println("Animal eats ");

//     }
// }
// class dog extends animal{//dog is child
//     void bark(){
//         System.out.println("Dog is barking");

//     }
// }
// public class inheritance{
//     public static void main(String[] args){
//         dog d = new dog();
//         d.eat();
//         d.bark();
//     }
// }
/*
Important rules :
child gets public and protected members 
private members are not directly acessable 
java supports only single inheritance for single class
*/




// class vehicle{
//     void start(){
//         System.out.println("The vehicle is starting");
//     }

// }
// class car extends vehicle{
//     void drive(){
//         System.out.println("You can drive the car");
//     }
// }
// public class inheritance{
//     public static void main(String[] args){
//         car v = new car(); 
//         v.start();
//         v.drive();
//     }
// }

class vehicle{
    void start(){
        System.out.println("The car starting......");
    }
}
class car extends vehicle{
    void drive(){
        System.out.println("The car is ready to drive");
    }
}
public class inheritance{
    public static void main(String[] args){
        car v = new car();
        v.start();
        v.drive();
    }
} 