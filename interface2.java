// import java.util.Scanner;

// interface Hospital {
//     void patients();
// }

// interface Parking {
//     void car();
// }

// class Admission implements Hospital {
//     @Override
//     public void patients() {
//         System.out.println("The admission process is completed.");
//     }
// }

// class Vehicles implements Parking {
//     @Override
//     public void car() {
//         System.out.println("The car is assigned in order for parking.");
//     }
// }

// public class interface2 {

//     // Method to validate name (only letters and spaces allowed)
//     public static String getValidName(Scanner sc, String message) {
//         String name;
//         while (true) {
//             System.out.println(message);
//             name = sc.nextLine();

//             if (name.matches("[a-zA-Z ]+")) {
//                 return name;
//             } else {
//                 System.out.println("Invalid input! Name must contain only letters.");
//             }
//         }
//     }

//     // Method to validate positive integer input
//     public static int getValidNumber(Scanner sc, String message) {
//         int number;
//         while (true) {
//             System.out.println(message);

//             if (sc.hasNextInt()) {
//                 number = sc.nextInt();
//                 sc.nextLine(); // clear buffer

//                 if (number > 0) {
//                     return number;
//                 } else {
//                     System.out.println("Number must be greater than 0.");
//                 }
//             } else {
//                 System.out.println("Invalid input! Enter numbers only.");
//                 sc.nextLine(); // clear wrong input
//             }
//         }
//     }

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         String name = getValidName(sc, "Enter your name:");//for assuring that only string
//         System.out.println("Entered name: " + name);
//         System.out.println(name + ", are there patients to register? (yes/no)");
//         String ans = sc.nextLine();
//         if (ans.equalsIgnoreCase("yes")) {//important
//             int count = getValidNumber(sc, "How many patients to register?");
//             for (int i = 1; i <= count; i++) {
//                 String patientName = getValidName(sc, 
//                         "Enter name of patient " + i + ":");
//                 System.out.println("Patient " + i + " registered: " + patientName);
//             }
//         } else {
//             System.out.println("No patients registered.");
//             return;
//         }
//         int cars = getValidNumber(sc, "Number of cars to park:");
//         System.out.println(cars + " cars are arranged for parking.");
//         // Using interface references (Good OOP design)
//         Hospital h = new Admission();
//         Parking p = new Vehicles();
//         h.patients();
//         p.car();
//         sc.close();
//     }
// }

// interface vehicle{
//     void start();
// }
// class car implements vehicle{
//     @Override
//     public void start(){
//         System.out.println("The car is ready:");
//     }
// }
// public class interface2{
//     public static void main(String[] args){
//         car c = new car();
//         c.start();
// //Here vehicele is abstract it cannot be installed
//     }
// }


interface Animal{//Reference is animal
    void bark();
}
class Dog implements Animal{//object type of dog
    @Override
    public void bark(){
        System.out.println("The dog is barking");
    }
}
public class interface2{
    public static void main(String[] args){
        Animal a = new Dog();
        a.bark();
    }
}
/*
Important:
Example :
Animal a = new Dog();
if animal has 
void bark();

and Dog  has 
void bar();
void eat();
You can call only a. bark(); not
a.eat();

object accessibility: Reference type-> compile time 
object execution:object type -> Run time
*/
