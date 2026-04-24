/*
Queue:First in first out (FIFO)
Add->Insert
remove -> Delete
Linked lsit because queue needs fast insert and remove
ArrayDequeue
PriorityQueue

Insted of remove we can use poll
poll->Returns null

*/


// import java.util.LinkedList;
// import java.util.Queue;
// public class queue{
//     public static void main(String[] args){
//         Queue<Integer> Queue = new LinkedList<>();
//         Queue.add(2);
//         Queue.add(5);
//         Queue.add(7);
//         Queue.add(1);
//         System.out.println(Queue);
//         Queue.remove();
//         System.out.println("The elemts after removing peek element  is "+ Queue.peek());
//     }
// }
import java.util.*;
class queue{
    public static void main(String[] args){
        Queue<Integer>qu = new LinkedList<>();
        //qu.add(10);
        //qu.add(20);
        //qu.add(30);
        //System.out.println(qu.peek());
        //System.out.println(qu.remove());
        qu.poll();
    }
}
