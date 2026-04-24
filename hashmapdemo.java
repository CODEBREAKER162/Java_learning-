/* 
Hashmap:
Part of java collection frame work

Hashmap store data in
key->value
keys are unique
values can duplicate 
order is not conform 
very fast O(1)

Not add put should be used
put(Key,Value)->Insert
get(Key)->Get value
Remove(Key)->Delete
ContainsValue(value)->Check value
Keyset()->Get all keys
values()->Get all values
*/



// import java.util.HashMap;
// public class hashmapdemo{
//     public static void main(String[] args){
//         HashMap <Integer,String> Map = new HashMap<>();
//         Map.put(1,"Rama");
//         Map.put(2,"Laxshman");
//         Map.put(3,"Gopal");
//         Map.put(4,"Harsih");
//         System.out.println(Map);
//         Map.get(0);
//         Map.remove(2);
//         System.out.println("Data after removing "+ Map);
//     }
// }

// import java.util.HashMap;

// public class hashmapdemo {
//     public static void main(String[] args){

//         HashMap<String, Integer> map = new HashMap<>();

//         map.put("Rama", 49);
//         map.put("Laxhman", 39);
//         map.put("Gopal", 34);
//         map.put("Harish", 33);

//         System.out.println(map);

//         // Print marks of Rama
//         System.out.println("Marks of Rama: " + map.get("Rama"));

//         // Check if student exists
//         if(map.containsKey("Rama")){
//             System.out.println("Rama exists in map");
//         }

//         // Print all students (keys)
//         for(String name : map.keySet()){
//             System.out.println("Student: " + name);
//         }
//     }
// }

