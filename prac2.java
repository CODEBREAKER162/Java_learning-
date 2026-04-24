/*
Arraylist:
add->to add elements
get->to get the element
remove->to remove the elment 
size->To check the size 
contains->Check the element
clear->Remove

add,clear, contain , get, size,remove
remove is for removing onme element
clear is for for clearing whole array
*/



/*
Linked list:
add->To add
addfirst->add first
add last->to add last
removelast->remove in last
removefirst->remove in first
*/
// import java.util.LinkedList;
// public class prac2{
//     public static void main(String[] args){
//         LinkedList<Integer>lk = new LinkedList<>();
//         lk.add(3);
//         lk.add(4);
//         lk.add(5);
//         System.out.println("Elements linked to list:.." + lk);
//         System.out.println("Get the element : " + lk.get(2) );
//         lk.addLast(7);
//         System.out.println("Add last element: " + lk);
//     }
// }


/*
Hashmap:
part of java collection frame work
*/
// import java.util.HashMap;
// public class prac2{
//     public static void main(String[] args){
//         HashMap<Integer,String> mp =new HashMap<>();
//         mp.put(1,"Rama");
//         mp.put(2,"Gamma");
//         mp.put(3,"Lakshman");
//         mp.put(4,"Beta");
//         System.out.println("These is the get list" + mp.get(0));
//         mp.get(0);
//         mp.remove(3);
//         System.out.println("Updated list " + mp);
//     }
// }


/*
Hashset does not maintain order and do not allow duplicates

add
remove 
clear
contains
size
isempty
iterator
// */
// import java.util.HashSet;
// public class prac2{
//     public static void main(String[] args){
//         HashSet<Integer>st = new HashSet<>();
//         st.add(2);
//         st.add(3);
//         st.add(7);
//         System.out.println(st);
//     }
// }

/*
Stack:
push->Add element
remove()->Remove top element
peel()->see the top element 
isEmpty()->Check the stach is empty or not 
pop remove the first element in stack in from 
of LIFO
// */
// import java.util.Stack;
// public class prac2{
//     public static void main(String[] args){
//         Stack<Integer> sk = new Stack<>();
//         sk.push(2);
//         sk.push(5);
//         sk.push(9);
//         System.out.println("The  element: " + sk);
//         System.out.println("The top element:" + sk.peek());
//         sk.remove(2);
//         System.out.println(sk);
    
//     }
// }




/*
Queue:First in first serve
Add->Insert
Remove->Delete
peek()->To see the fisrt element
size()->Count
*/


// import java.util.LinkedList;
// import java.util.Queue;
// public class prac2{
//     public static void main(String[] args){
//         Queue <Integer> qu = new LinkedList<>();
//         qu.add(2);
//         qu.add(4);
//         qu.add(9);
//         System.out.println(qu);
//         qu.remove(2);
//         System.out.println(qu);
//     }
// }




/*
Iterator:
A tool used ot move through a collection one element at a time 


In iterator we have the string builder diffrent 
ArrayList also we have first then from the based of t
*/


// import java.util.ArrayList;
// import java.util.Iterator;
// public class prac2{
//     public static void main(String[] RGS){
//         ArrayList<Integer> lk = new ArrayList<>();
//         lk.add(3);
//         lk.add(5);
//         lk.add(8);
//         System.out.println(lk);
//         Iterator<Integer> it= lk.iterator();
//         while(it.hasNext()){
//             int num =it.next();
//             if(num ==5){
//                 it.remove();
//             }
//         }
//         System.out.println(lk);
//     }
// }


/*\
Exception :An unexpected  problem in occers in code to protect it 
*/

//ArithmeticException is used for arthematic operations
// public class prac2{
//     public static void main(String[] args){
//         try{
//             int x = 10;
//             int y = 0;
//             int result = x-y;
//              System.out.println(result);
//         }
//         catch(ArithmeticException e){
//             System.out.println("Arithematic error...");
//         }
       
//     }
// }

//NullPointException
//Nullpointer Exception e is used when the object is created but not used 
// public class prac2{
//     public static void main(String[] args){
//         try{
//             String name=null;
//             System.out.println(name.length());
//         }
//         catch(NullPointerException e){
//             System.out.println("Data is not filled ");
//         }
//     }
// }

//Exception:
/*
Exception e is the main parent exception of all exceptions 
*/
// public class prac2{
//     public static void main(String[] args){
//         try {
//             int x =10;
//             int y =0;
//             int  result =x/y;
//         } catch (Exception e) {
//             System.out.println("Un defined operator");
//         }
//     }
// }


/*
Throw:
mutuallycreate an error when you  detect a wrong situation

// */
// public class prac2{
//     public static void main(String[] args){
//         int age =15;
//         try{
//             if(age<18){
//                 throw new ArithmeticException("Not elgible to vote");
//             }
//         }
//         catch(ArithmeticException e){
//             System.out.println(e.getMessage());
//         }
//         System.out.println("Program continues");
//     }
// }

// class Node{
//     int data;
//     Node next;
//     Node(int data){
//         this.data = data;
//         this.next = null;
//     }
// }
// class prac2{
//     Node head;
//     void printlist(){
//         Node temp = head;
//         while(temp != null){
//             System.out.println(temp.data+ "->");
//             temp = temp.next;
//         }
//     }
//     void insertFirst(int data){
//         Node newNode = new Node(data);
//         newNode.next = head;
//         newNode =  head;
//     }
//     void insert(int data){
//         Node newNode = new  Node(data);
//         if(head ==null){
//             head = newNode;
//             return;
//         }
//         Node temp = head;
        
       
//     }
// }
import java.util.Scanner;
class prac2{
    public static void main(String[] args){
        Scanner sc = new  Scanner(System.in);
        while(true){
            System.out.println("What do you want to perform\n");
            System.out.println(" 1.Insert text");
            System.out.println("\n 2.Delete text");
            System.out.println("\n 3.Print text");
            System.out.println("\n 4.Exiting");
            int choice = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter your choice from 1 - 3 in numericals");
            if(choice==1){
                System.out.println("Start typing...");
                String input = sc.nextLine();
                System.out.println("You entered :" + input);
            }
            else if(choice ==2 ){
                System.out.println("Delete operation is activated:");
            }
            else if(choice==3){
                System.out.println("Text print is activated");
            }
            else{
                System.out.println("Exiting.");
            }
            sc.close();


        }
 
    }
}