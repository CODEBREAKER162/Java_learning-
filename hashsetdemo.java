/*

Hashset:
Hashset does not allow the duplicate
Does not maintain order
is veryfast O(1) average time
*/
// import java.util.HashSet;

// public class hashsetdemo {
//     public static void main(String[] args){

//         HashSet<String> set = new HashSet<>();

//         set.add("Rama");
//         set.add("Shiva");
//         set.add("Gopal");

//         System.out.println(set);
//     }
// }
// import java.util.HashSet;
// public class hashsetdemo{
//     public static void main(String[] args){
//         HashSet<Integer> Set =new HashSet<>();
//         Set.add(1);
//         Set.add(2);
//         Set.add(3);
//         System.out.println(Set);
//     }
// }
import java.util.LinkedHashSet;
public class hashsetdemo{
    public static void main(String[] args){
        LinkedHashSet<Integer> Set =new LinkedHashSet <>();
        Set.add(0);
        Set.add(1);
        Set.add(3);
        Set.add(5);
        Set.add(9);
        Set.add(0);
    }
}