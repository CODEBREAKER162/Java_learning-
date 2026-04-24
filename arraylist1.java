/*
Collections:List 
arraylist 
Linked list 


set(No duplicate)
hashset

map(Key-value pairs )
hashmap

Queue/Stack




Arraylist :
add()->Insert
get()->Acess element
remove()->Delete element
// size()->Get size
contains()->Check elemetns 
clear()->Remove
*/

// import java.util.ArrayList;

// class arraylist {
//     public static void main(String[] args) {

//         ArrayList<Integer> list = new ArrayList<>();

//         list.add(10);
//         list.add(20);
//         list.add(30);

//         System.out.println(list);   

//         System.out.println(list.get(1));  

//         list.remove(1);  

//         System.out.println(list);   
//     }
// }

// import java.util.ArrayList;
// public class arraylist{
//     public static void main(String[] args) {
//         ArrayList<String> list= new ArrayList<>();
//         list.add("Rama");
//         list.add("Gopal");
//         list.add("Harish");
//         System.out.println(list);
//         list.remove(2);
//         System.out.println(list);
//     }
// }


//using for loop:
import java.util.ArrayList;
public class arraylist1{
    public static void main(String[] args){
        ArrayList<String> list = new ArrayList<>();
        list.add("Rama");
        list.add("Gopal");
        list.add("Shiva");
        for(String student:list){//Whie using this loop removing is not possible exception and no changes
            System.out.println(student);
        }
    }
}