/*
Two pointer problem is the insted of using two nested loops 
we use two indexes
*/
// public class twopointer{
//     public static void main(String[] args){
        // int arr[]= {1,2,3,4,5,6};
//         int target = 7;
//         int left = 0;
//         int right = arr.length-1;
//         while(left<right){
//             int sum = arr[left]+arr[right];
//             if(sum ==target){
//                 System.out.println(arr[left] + " " + arr[right]);
//                 break;
//             }else if(sum<target){
//                 left++;//move left pointer right 
//             }
//             else{
//                 right--;//move right pointer left 
//             }
//         }
       
//     }
// }



// public class twopointer{
//     public static void main(String[] args){
//         String word = "mam";
//         int left=0;
//         int right = word.length()-1;
//         while(left<right){
//             if(word.charAt(left)!=word.charAt(right)){
//                 System.out.println("Not a palandrom");
//                 return;
//             }
//                 left++;
//                 right--;
//         }
//         System.out.println("Palandrom");
    
        
//     }
// }
// import java.util.Scanner;
// public class twopointer{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the word");
//         String word = sc.nextLine();
//         System.out.println("Entered word is:" + word);
//         int left = 0;
//         int right = word.length()-1;
//         while(left<right){
//             if(word.charAt(left)<word.charAt(right)){
//                 System.out.println("Not a palandrom");
//                 return;
//             }
//             left++;
//             right--;
//         }
//         System.out.println("Palandrom");
//     }
// }

// public class twopointer{
//     public static void main(String[] args){
//         int arr[] ={1,3,3,4,4,4};// -> {1,2,3,4,2,2,3,4,4};
//         int unq_num_broke = 0;
//         for(int i = 1 ; i < arr.length;++i){
//             if(arr[unq_num_broke] != arr[i]){
//                 unq_num_broke++;
//                 arr[unq_num_broke] = arr[i];
//             }
//         }
//         System.out.print("[");
//         for(int i = 0 ; i <= unq_num_broke;++i)System.out.print(arr[i] + " ");
//         System.out.print("]");
//     }
// }

// public class SlidingWindow {
//     public static void main(String[] args) {
//         int arr[] = {2, 1, 5, 1, 3, 2};
//         int k = 3;   
//         int windowSum = 0;
//         for(int i = 0; i < k; i++){
//             windowSum += arr[i];
//         }
//         int maxSum = windowSum;
//         for(int i = k; i < arr.length; i++){
//             windowSum += arr[i];     
//             windowSum -= arr[i - k]; 
//             if(windowSum > maxSum){
//                 maxSum = windowSum;
//             }
//         }
//         System.out.println("Maximum sum of subarray of size " + k + " is: " + maxSum);
//     }
// }



// public class SlidingWindows{
//     public static void main(String[] args){
//         int arr[]={2,1,5,1,3};
//         int windowsum =0;
//         int k = 3;
//         for(int i =0 ;i<k;i++){
//             windowsum +=1;
//         }
//         int maxsum = windowsum;
//         for(int i=k;i<arr.length;i++){
//             windowsum +=arr[i];
//             windowsum -=arr[i-k];
//             if(windowsum>maxsum){
//                 maxsum = windowsum;
//             }
//         }
//         System.out.println("Maximum sum of subarray of size of size"+ k + "is " + maxsum);
//     }
// }


// public class SlidingWindows{
//     public static void main(String[] args){
//         int arr[] = {1,2,3,4,5,6};
//         int windowsum =0;
//         int k =3;
//         for(int i =0;i<k;i++){
//             windowsum +=arr[i];
//         }
//         int maxsum = windowsum;
//         for(int i =k;i<arr.length;i++){
//             windowsum +=arr[i];
//             windowsum -=arr[i-k];
//             if(windowsum>maxsum){
//                 maxsum = windowsum;


//             }

//         }
//         System.out.println(maxsum);

//     }
// }


// public class SlidiWindow{
//     public static void main(String[] args){
//         int[] arr ={1,2,3,4,5,6};
//         int target = 9;
//         int left = 0;
//         int right = arr.length-1;
//         boolean found = false;   // to track result
//         while(left < right){
//             int sum = arr[left] + arr[right];
//             if(sum == target){
//                 System.out.println("Pair found: " + arr[left]+" "+arr[right]);
//                 found = true;
//                 break;
//             }
//             else if(sum < target){
//                 left++;
//             }
//             else{
//                 right--;
//             }
//         }
//         if(found == false){
//             System.out.println("No pair found");
//         }
//     }
// }
// import java.util.Scanner;

// public class twopointer{

//     public static void main(String[] args){

//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter any word:");
//         String word = sc.nextLine();

//         int left = 0;
//         int right = word.length()-1;

//         while(left < right){

//             if(word.charAt(left) != word.charAt(right)){
//                 System.out.println("Entered word is not a palindrome");
//                 return;
//             }

//             left++;
//             right--;
//         }
//         System.out.println("Palindrome");
//     }
// }

import java.util.Scanner;

public class ReverseTwoPointer{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a word:");
        String word = sc.nextLine();

        char arr[] = word.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while(left < right){

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        System.out.println("Reversed word:");

        for(char c : arr){
            System.out.print(c);
        }

    }
}