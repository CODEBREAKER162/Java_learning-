/*
FIFO:
First in first out 
pop->Last element,remove->First element 
add()->Insert
Remove()->Front remove
peek()->Returns front element without removing
*/
import java.util.LinkedList;
import java.util.Queue;
public class fifo{
    public static void main(String[] args){
        Queue<Integer> qu = new LinkedList<>();
        qu.add(1);
        qu.add(2);
        qu.add(4);
        System.out.println(qu);
        System.out.println(qu.peek());
        System.out.println(qu.remove());
        System.out.println(qu);
    }
}