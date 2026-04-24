/*
Throw:
We need to use throe means 
when we are in emergency and what to 
stop the code immediatly so we throw
*/
// import java.util.Scanner;
// class throw1{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your name:");
//         String name = sc.nextLine();
//         System.out.println("Enter your age:");
//         int age = sc.nextInt();

//         try{
//             if(age<=18){
//                 throw new ArithmeticException("Your not an elgible to vote");
//             }
//             System.out.println("You can vote");
//         }catch(ArithmeticException e){
//              System.out.println(e.getMessage());
//         }
//         System.out.println("Program countinuse:");
//         sc.close();
        
//     }

// }
//Execution does not continue after throw
// class throw1{
//     public static void main(String[] args){
//         try{
//             System.out.println("Start");
//             throw new ArithmeticException("Error");
//         }catch(ArithmeticException e){
//             System.out.println("Caught");
//         }
//     }
// }


// class throw1{ 
//     public static void main(String[] args){
//         int age=10;
//         try{
//             if(age<=18){
//                 throw new ArithmeticException("Not elgible");
//             }
//             System.out.println("You cant vote:");
//             }catch(ArithmeticException e){
//                 System.out.println(e.getMessage());
//             }
//             System.out.println("you cannot vote:");


//     }
    /*
    Class variables belong to an object.
When object is created, JVM prepares complete memory for it.

Local variables belong to method execution.
They are temporary and must be explicitly assigned.


    🔥 Important Concept

Only local variables must be manually initialized.

Class variables (static or instance) are automatically initialized by JVM.



static variable is handeled by jvm and local variable is handeled by  user
    */
// class throw1{
//          static int x;
   
//     public static void main(String[] args){
//         int y = x;

//     }
// }

// class throw1 {
//     int a;
//     static int b;

//     public static void main(String[] args) {
//         throw1 d = new throw1();
//         System.out.println(d.a);
//         System.out.println(b);
//     }
//}
/*
instance variable(int a) default 0


Can directly access static variables

Cannot directly access instance variables

*/
// class throw1{
//     public static void main(String[] args){
//         int age = 15;
//         try{
//             if(age<18){
//                 throw new ArithmeticException("You cant vote");
//             }
//             System.out.println("You can vote:");
//         }catch(ArithmeticException e){
//             System.out.println("Programming.....");
//         }
//     }
// }


public class throw1 {
    public static void main(String[] args) {

        try {
            checkAge(15);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void checkAge(int age) {
        if (age < 18) {
            throw new ArithmeticException("Not eligible");
        }
        System.out.println("Eligible");
    }
}
