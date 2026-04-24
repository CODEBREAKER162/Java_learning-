//Method return value :A method that return the value is the method that 
//performs the task and sends back the return value.
//We use it when result is needed later 
/*
Static void add() 

*/
// class methodreturn{
//     static int add(int a , int b){
//         int sum = a + b;
//         return sum;
//     }
//     public static void main(String[] args){
//         int result = add(5,3);
//         System.out.println(result);
//     }

// }

class methodreturn{
    static int square(int num){
        int result  =num*num;
        return result;
    }
    public static void main(String[] args){
        int result  = square(5);
        System.out.println("This is the result: " + result);

    }
}

/*
imp:
->If we forget return in non-void method compiler time error
->A void cannot return a value 
->  Square returns value

*/