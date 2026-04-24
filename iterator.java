/*
Iterator:
To gothrough elements safely 
Object used to move elemets one by one in line 
*/


// import java.util.ArrayList;
// import java.util.Iterator;

// public class iterator {
//     public static void main(String[] args){

//         ArrayList<String> list = new ArrayList<>();

//         list.add("Rama");
//         list.add("Gopal");
//         list.add("Harish");

//         Iterator<String> it = list.iterator();

//         while(it.hasNext()){
//             System.out.println(it.next());
//         }
//     }
// }

import java.util.ArrayList;
import java.util.Iterator;
public class iterator{
    public static void main(String[] args){
        ArrayList <Integer> list= new ArrayList<>();
        list.add(2);
        list.add(4);
        list.add(5);
        list.add(8);
        Iterator<Integer> it = list.iterator();
            while(it.hasNext() ){
                int num = it.next();
                if(num ==2){
                    it.remove();
                }
            }
            System.out.println(list);


    }
}