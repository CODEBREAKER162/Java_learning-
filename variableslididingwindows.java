/*
Variable sliding windows:
->Windows size is fixed.
->Window size changed dempending upon condition



Length of window = right - left + 1


*/
import java.util.HashSet;
public class variableslididingwindows{
    public static void main(String[] args){
        String s = "abcabcbb";
        HashSet<Character>set = new HashSet<>();
        int left = 0;
        int maxlength=0;
        for(int right =0;right<s.length();right++){
            while(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxlength =Math.max(maxlength,right-left+1);
        }
        System.out.println(maxlength); 
    }     
}

