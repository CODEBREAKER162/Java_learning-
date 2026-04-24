/*
Method_overloading
Method overloading means having mmultiple methods with the same name
but diffrent parameters inside the same class

We use it because we want to perform several operations
with  nummber  of inputs and 
with diffrent iputs 

*/
// class methodoverloading{
//     static int add(int a , int b){
//         return a + b;
//     }
//     static int product(int x , int y){
//         return x * y;
//     }
//     static int divide(int x , int y ){
//         return x / y;
//     }
//     public static void main(String[] args){
//         int result = add(5,6);
//         int mul = product(4,89);
//         int divide = divide(2,9);
//         System.out.println(result);
//         System.out.println(mul);
//         System.out.println(divide);


        

//     }
// }

class methodoverloading{
    static int multiply(int a , int b){
        return a * b;
    }
    static int multiply(int a , int b , int c){
        return a * b * c;
    }
    public static void main(String[] args){
        int result = multiply(2,3,4);
        int res = multiply(3,8);
        System.out.println(res);
        System.out.println(result);
        


    }
}
//overloading depends on number of , type of , order of parameters



