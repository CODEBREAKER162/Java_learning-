/*
Stack is used in valid parantheses
Expression evalution
DFS later 
Monotonic stack problems later

Stack ->LIFO
push,pop->Removes top element
peek()->Return top element without removing 
isEmpty()

Peranthesis logic:
()->valid
([])->valid
(]->Invalid
([)]->Invalid



*/
// import java.util.Stack;
// public class stack{
//     public static void main(String[] args){
//         Stack<Integer>st  =new Stack<>();
//         st.push(2);
//         st.push(3);
//         st.push(6);
//         System.out.println("These are the elements :" + st);
//         System.out.println("The top element :" + st.peek());
//         st.pop();
//         System.out.println("The new elemetns :" + st + st.isEmpty());


//     }
// }

// import java.util.Stack;
// public class stack{
//     public static void main(String[] args){
//         Stack<Integer> st = new Stack<>();
//         st.push(1);
//         st.push(2);
//         st.push(3);
//          System.out.println(st);
//     }
// }
/*
When stack is under flow 
top ==size-1

when popping empty stack 
top =-1



Satck size top +1
Stack full top ==size -1
Stack empty top==-1
*/
// class stack { // Changed name to avoid confusion with Java's built-in Stack
//     int arr[] = new int[5];
//     int top = -1;

//     void push(int x) {
//         if (top == 4) {
//             System.out.println("Overflow");
//             return;
//         }
//         top++;
//         arr[top] = x;
//         System.out.println("Pushed: " + x);
//     }

//     // Note: removed (int x) because pop doesn't need input
//     void pop() { 
//         if (top == -1) {
//             System.out.println("Underflow");
//             return;
//         }
//         System.out.println("Removed element: " + arr[top]);
//         top--;
//     }

//     void peek() {
//         if (top == -1) {
//             System.out.println("Empty");
//             return;
//         }
//         System.out.println("Top element: " + arr[top]);
//     }

//     // THE FIX: Main is now INSIDE the class
//     public static void main(String[] args) {
//         stack st = new stack(); // Using YOUR custom class
//         st.push(10);
//         st.push(20);
//         st.peek();
//         st.pop();
//         st.peek();
//     }
// }

/*
Next great element
Stack logic
Problem solving pattern
Used in many LeetCode problems
*/
// import java.util.*;
// class stack{
//     public static void main(String[] args){
//         int arr[]={4,5,2,10};
//         Stack<Integer>st=new Stack<>();
//         int result[]= new int [arr.length];
//         for(int i= arr.length-1;i>=0;i--){
//             while(!st.isEmpty() && st.peek()<=arr[i]){
//                 st.pop();
//             }
//             if(st.isEmpty()){
//                 result[i] = -1;
//             }
//             else{
//                 result[i]= st.peek();
//             }
//             st.push(arr[i]);
//         }
//         System.out.println(Arrays.toString(result));
//     }
// }


// import java.util.*;
// public class stack{
//     public static void main(String[] args){
//         int arr[]={4,5,2,10};
//         Stack<Integer>st = new Stack<>();
//         int result[] =new int[arr.length];
//         for(int i=arr.length-1;i>0;i++){
//             while(st.isEmpty() && st.peek()<=arr[i]){
//                 st.pop();
//             }
//             if(st.isEmpty()){
//                 result[i]= -1;
//             }
//             else{
//                 result[i] = st.peek();
//             }
//             st.push(result[i]);
//         }
//         System.out.println(Arrays.toString(result));
//     }
// }
// import java.util.*;
// public class stack{

//     public static void main(String[] args){

//         int arr[] = {4,5,2,10};

//         Stack<Integer> st = new Stack<>();

//         int result[] = new int[arr.length];

//         for(int i=arr.length-1;i>=0;i--){

//             while(!st.isEmpty() && st.peek() >= arr[i]){
//                 st.pop();
//             }

//             if(st.isEmpty()){
//                 result[i] = -1;
//             }
//             else{
//                 result[i] = st.peek();
//             }

//             st.push(arr[i]);
//         }
//         System.out.println(Arrays.toString(result));
//     }
// }


// import java.util.*;
// class stack{
//     public static void main(String[] args){
//         int price[] ={100,80,60,70,60,75,85};
//         int span [] = new int [price.length];
//         Stack<Integer>st = new Stack<>();
//         for(int i=0;i<price.length;i++){
//             while(!st.isEmpty() &&price[st.peek()]<=price[i]){
//                 st.pop();
//             }
//             if(st.isEmpty()){
//                 span[i]=i+1;
//             }
//             else{
//                 span[i]=i-st.peek();
//             }
//             st.push(i);
//         }
//         System.out.println(Arrays.toString(span));


//     }
// }

// import java.util.*;
// class stack{
//     public static void main(String[] args){
//         int price[]={10,4,2,20,40,12,30};
//         Stack<Integer>st = new Stack<>();
//         int span[] = new int[price.length];
//         for(int i =0;i<price.length;i++){
//             while(!st.isEmpty() && price[st.peek()]<price[i]){
//                 st.pop();
//             }
//             if(st.isEmpty()){
//                 span[i]= -1;
//             }
//             else{
//                 span[i]=price[st.peek()];
//             }
//             st.push(i);
//         }
//         System.out.println(Arrays.toString(span));
//     }
// }




// import java.util.Stack;
// class stack{
//     public static void main(String[] args){
//         String str = "hello";
//         Stack<Character>st = new Stack<>();
//         for(int i =0 ;i<str.length();i++){
//             st.push(str.charAt(i));
//         }
//         while(!st.isEmpty()){
//             System.out.print(st.pop());
//         }
//     }
// }



// import java.util.*;

// class stack {

//     Stack<Integer> st;

//     // Constructor
//     stack() {
//         st = new Stack<>();
//     }

//     // Push element
//     void push(int val) {
//         st.push(val);
//     }

//     // Pop element
//     int pop() {
//         if(st.isEmpty()) {
//             System.out.println("Stack Underflow");
//             return -1;
//         }
//         return st.pop();
//     }

//     // Peek element
//     int peek() {
//         if(st.isEmpty()) {
//             System.out.println("Stack Empty");
//             return -1;
//         }
//         return st.peek();
//     }

//     // Check if empty
//     boolean isEmpty() {
//         return st.isEmpty();
//     }

//     // Size of stack
//     int size() {
//         return st.size();
//     }

//     // Print all elements
//     void printStack() {
//         System.out.println(st);
//     }

//     // Reverse stack (optional utility)
//     void reverse() {
//         Stack<Integer> tempStack = new Stack<>();
//         while(!st.isEmpty()) {
//             tempStack.push(st.pop());
//         }
//         st = tempStack;
//     }

//     // Clear stack
//     void clear() {
//         st.clear();
//     }

//     // Main method to test
//     public static void main(String[] args) {
//         stack st = new stack();

//         st.push(10);
//         st.push(20);
//         st.push(30);
//         st.printStack(); // [10, 20, 30]

//         System.out.println(st.pop()); // 30
//         System.out.println(st.peek()); // 20

//         System.out.println("Size: " + st.size()); // 2

//         st.reverse();
//         st.printStack(); // [20, 10]

//         System.out.println("Empty? " + st.isEmpty()); // false

//         st.clear();
//         System.out.println("Empty? " + st.isEmpty()); // true
//     }
// }


// import java.util.*;

// class stack{

//     Stack<Character> st = new Stack<>();

//     // PUSH
//     void push(char c){
//         st.push(c);
//     }

//     // POP
//     char pop(){
//         if(st.isEmpty()){
//             return '#';   // special value
//         }
//         return st.pop();
//     }

//     // PEEK
//     char peek(){
//         if(st.isEmpty()){
//             return '#';
//         }
//         return st.peek();
//     }

//     // CHECK EMPTY
//     boolean isEmpty(){
//         return st.isEmpty();
//     }

//     // PRINT STACK
//     void print(){
//         System.out.println(st);
//     }

//     // REVERSE STRING USING STACK
//     void reverseString(String str){

//         for(int i=0;i<str.length();i++){
//             st.push(str.charAt(i));
//         }

//         while(!st.isEmpty()){
//             System.out.print(st.pop());
//         }

//         System.out.println();
//     }

//     public static void main(String[] args){

//         stack obj = new stack();

//         obj.push('A');
//         obj.push('B');
//         obj.push('C');

//         obj.print();   // [A, B, C]

//         System.out.println(obj.pop()); // C

//         obj.print();   // [A, B]

//         obj.reverseString("HELLO");
//     }
// }


