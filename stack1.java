import java.util.Stack;
public class stack1{
    public static void main(String[] args){
        Stack<Integer>Stack = new Stack<>();
        Stack.push(1);
        Stack.push(5);
        Stack.push(6);
        System.out.println("These are the elemetn :"+ Stack);
        System.out.println("This is the top element: to peek "+ Stack.peek());
        Stack.pop();
        System.out.println("This is the removed elemment:"+Stack.pop());
    }
}
/*
Stack : Last in first out (LIFo)
push()->Add element
remove()->Remove top element
peel()->See the top element 
isEmpty()->Check the stack is empty or not?

pop remove the first element in stack in form of LIFO


*/
