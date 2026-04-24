/*
Hashmap stores data like dictionary:
get,remove, size(),put,containsKey

keySet(->Only integer
valueSet())->Values only
enterySet()->int + val

*/


// import java.util.HashMap;
// public class HashmapFrequency {
//     public static void main(String[] args){
//         HashMap<Integer,String>map= new HashMap<>();
//         map.put(1,"Rama");
//         map.put(2,"Gopal");
//         map.put(3,"Harish");
//         // System.out.println(map);
//         // System.out.println(map.get(1));
//         // System.out.println(map.containsKey(1));
//         // System.out.println(map.size());
//         for(String data:map.values()){
//             System.out.println(data);
//         }
//         for(Integer data:map.keySet()){
//             System.out.println(data);


//         }
//     }
// }

// import java.util.HashMap;
// import java.util.Map; // Capital M here

// public class HashmapFrequency {
//     public static void main(String[] args) {
//         String n = "banana";
//         HashMap<Character, Integer> map = new HashMap<>();
        
//         for (int i = 0; i < n.length(); i++) {
//             char ch = n.charAt(i);
//             if (map.containsKey(ch)) {
//                 int value = map.get(ch);
//                 map.put(ch, value + 1);
//             } else {
//                 map.put(ch, 1);
//             }
//         }
//         /*
//         for(Character key:map.keySet()){
//         map.get(key);
//         }
        
//         */
        
    

//         // CORRECTED LOOP:
//         // 1. Map.Entry (Capital M and E)
//         // 2. entrySet() (Check the spelling)
//         // 3. Removed the semicolon (;) at the end of the 'for' line
//         for (Map.Entry<Character, Integer> entry : map.entrySet()) {
//             System.out.println(entry.getKey() + " " + entry.getValue());
//         }
//     }
// }
// import java.util.HashMap;
// import java.util.Map;
// public class HashmapFrequency {
//     public static void main(String[] args) {
//         HashMap<String, Integer> map = new HashMap<>();
//         map.put("Rama", 85);
//         map.put("Gopal", 90);
//           map.put("Krishna",95);
//         map.put("Shiva", 88);

//         // You must add this loop to define what 'entry' is!
//             map.put("Krishna",95);
//             map.remove("Rama");
//             map.remove("Shiva");
//             for(Map.Entry<String ,Integer>entry:map.entrySet()){//No e
//                 System.out.println(entry.getKey() + "Scored " + entry.getValue());
//             }
//         }
//     }
// import java.util.HashMap;
// public class HashmapFrequency{
//     public static void main(String[] args){
//         int arr[]  ={2,7,11,15};
//         int target = 9;
//         HashMap<Integer,Integer>hs =new HashMap<>();
//         for(int i =0;i<arr.length;i++){
//             int needed = target - arr[i];
//             if(hs.containsKey(needed)){
//                 System.out.println("Answer found");
//                 System.out.println(arr[i] + " " + needed);
//                 return;
//             }
//             hs.put(arr[i],i);
//         }
//         System.out.println("Not found");
//     }
// }
import java.util.HashMap;
public class HashmapFrequency{
    public static void main(String[] args){
        HashMap<String ,Integer> map= new HashMap<>();
        map.put("Rama",1);
        map.put("Gopal",2);
        map.put("Shiva",3);
        for(HashMap.Entry<String,Integer>entry:map.entrySet()){
            System.out.println(entry.getKey()+" "+ entry.getValue());
        }
    }
}