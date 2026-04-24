//ArthmeticException e
//NullPointerException e
//Exception e




/*
Exheption handeling:
An unwanted event that stops normal execution of program.

example:
int a = 10;
int b = 0;
System.out.println(a / b);  // ❌ Crash
Arthematic exception :
program stops immediatly
crash = exeption

why:
without handling = program terminates.
with handling = program safe




Sysntax:
try{
//risk code
}
catch(Exeption type e){
//handling code
}
*/
// public class exheptionh{
//     public static void main(String[] args){
//         try{
//             int a = 0;
//             int b = 0;
//             int result = a/b;
//         }
//         catch(ArithmeticException e){
//             System.out.println("Cannot divide");
//         }
//         System.out.println("Program....is continuing");
//     }
// }

// public class exheptionh{
//     public static void main(String[] args){
//         try{
//             int x  = 10/0;
//         }
//         catch(NullPointerException e){
//             System.out.println("Handel");
//         }
//     }
// }



// public class exheptionh{
//     public static void main(String[] args){
    //     try{
    //         int arr[]  = new int[5];
    //         arr[10] = 50;
    //     }
    //     catch(ArithmeticException e){
    //         System.out.println("Arithemetic error");
              
    //     }
    //     catch(ArrayIndexOutOfBoundsException e){
    //         System.out.println("Generall error");
    //     }
    // }
   
//     }
// }
// public class exheptionh{
//     public static void main(String[] args){
//         try{
//             int x = 5/0;
//         }
//         catch(Exception e){
//             System.out.println("handel");
//         }
//     }
// }


// class exheptionh{
//     public static void main(String[] args){
//         try{
//             int x = 5/0;
//         }
//         catch(Exception e){
//             System.out.println("Handel:");
//         }
//     }
// }

class exheptionh{
    public static void main(String[] args){
        try{
            int x = 5;
            int y =0;
            int res = x/y;
        }
        catch(ArithmeticException e){
            System.out.println("Processing...");
        }
        
    }
}