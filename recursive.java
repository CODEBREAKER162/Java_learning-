/*
Recurstion:
A function calls itself to solve smaller 
verstion of problems



When you call factorial or anything the smallest fact returns first 
example:
If you call fact(5)then fact(1) comes first


Recurtion is mostly like Do current work + Trust recursion for rest



-------------------------------------------------------


Recurtion tree think:
This is needed for
Fibonacci
Backtracking
DFS
Dynamic programming

*/






// public class recursion{
//     static void printNum(int n){
//         if(n==0){
//             return;
//         }
//         System.out.println(n);
//         printNum(n-1);
//     }
//     public static void main(String[] args){
//         printNum(5);
//     }
// }

// public class recursion{
//     static int fact(int n){
//         if(n==1)
//             return 1;
//         return n * fact(n-1);
//     }
//     public static void main(String[] args){
//         System.out.println(fact(5));
//     }
// }

// public class recursion { // Class names should be capitalize
//     static int addSum(int n) {
//         // 1. Base Case: Stops the recursion
//         if (n == 0) {
//             return 0; 
//         }
        
//         // 2. Recursive Step: The function calls itself
//         // This adds 'n' to the result of the function with 'n-1'
//         return n + addSum(n - 1);
//     }

//     public static void main(String[] args) {
//         int result = addSum(5);
//         System.out.println("The sum is: " + result); // Output: 15
//     }
// }


// public class recursion{
//      static int fact(int n){
//         if(n ==0){
//             return 1;
//         }
//         return n * fact(n-1);
//     }
//     public static void main(String[] args){
//         System.out.println(fact(5));
//     }
// }


// public class recursive{
//     static int addnum(int n){
//         if(n==0){
//             return 0;
//         }
//         return n + addnum(n-1);
//     }
//     public static void main(String[] args){
//         System.out.println(addnum(2));

//     }
// }


//Fibonnaci
public class recursive{
    static int fibo(int n){
        if(n==0)
            return 0;
        if(n==1)
            return 1;
        return fibo(n-1) + fibo(n-2);
    }
    public static void main(String[] args){
        System.out.println(fibo(5));
        //Fib of n depends on previous two elements 
    }
}
