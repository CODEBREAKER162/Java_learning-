/*
polymorphism means one name several forms
Two types of polymorphism 
-->method over loading  compile-time polymorphism
-->Runtime error method overrinding
*/

// class animal{
//     void eat(){
//         System.out.println("The dog is eating");
//     }
// }
// class dog extends animal{
//     void sound(){
//         System.out.println("The dog is barking");
//     }
// }
// class polymorphism{
//     public static void main(String[] args){
//         dog d = new dog();
//         d.eat();
//         d.sound();
//     }
// }

// class Shape {

//     void draw() {
//         System.out.println("Drawing Shape");
//     }
// }

// class Circle extends Shape {

//     @Override
//     void draw() {
//         System.out.println("Drawing Circle");
//     }
// }

// public class polymorphism {
//     public static void main(String[] args) {

//         Shape s = new Circle();   // Upcasting
//         s.draw();                 // Runtime Polymorphism
//     }
// }


// class cash{
//     void pay(double amount){
//         System.out.println("Processing genric payment of " + amount);
//     }
// }
// class creditcard extends cash{
//     @Override
//     void pay(double amount){
//         System.out.println("paid  "+ amount + " Using credit card");
//     }
// }
// class UPI extends cash{
//     @Override
//     void pay(double amount){
//         System.out.println("Paid " + amount + " Using UPI");
//     }
// }
// class netbanking extends cash{
//     @Override
//     void pay(double amount){
//         System.out.println("paid" + amount + " By netbanking");
//     }
// }
// class polymorphism{
//     public static void main(String[] args){
//         cash p1 = new creditcard();
//         cash p2 = new UPI();
//         cash p3 = new netbanking();
//         p1.pay(2000);
//         p2.pay(5000);
//         p3.pay(1200);
        




//     }
// }

// class shapes{
//     void drawing(){
//         System.out.println("Drawing shapes ");
//     }
// }
// class rectangle extends shapes{
//     @Override
//     void drawing(){
//         System.out.println("Rectangle is drawn");
//     }
// }
// class square extends shapes{
//     @Override
//     void drawing(){
//         System.out.println("Square is drawn");
//     }
// }
// class triangle extends shapes{
//     @Override
//     void drawing(){
//         System.out.println("Triangle is drawn");
//     }
// }
// class polymorphism{
//     public static void main(String[] args){
//         shapes s1 = new rectangle();
//         shapes s2 = new square();
//         shapes s3 = new triangle();
//         s1.drawing();
//         s2.drawing();
//         s3.drawing();
        
//     }
// }
//This is the run time polymorphism

// class Calculator {

//     // Method 1
//     int add(int a, int b){
//         return a + b;
//     }

//     // Method 2 (different parameters)
//     int add(int a, int b, int c){
//         return a + b + c;
//     }

//     // Method 3 (different datatype)
//     double add(double a, double b){
//         return a + b;
//     }
// }

// public class polymorphism {

//     public static void main(String[] args){

//         Calculator c = new Calculator();

//         System.out.println(c.add(10, 20));        // 2 parameters
//         System.out.println(c.add(10, 20, 30));    // 3 parameters
//         System.out.println(c.add(5.5, 2.5));      // double parameters
//     }
// }
//Th
// 
//is is compile time 
 class car{
    void breake(){

    }
    void start(){
        System.out.println("The car is starting....");
    }
}
class ride extends car{
    @Override
    void breake(){
        System.out.println("The car breaks are in good condition...");
    }
}
public class polymorphism{
    public static void main(String[] args){
        car c = new ride();
        c.start();
        c.breake();
    }
}