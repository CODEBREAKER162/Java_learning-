import java.util.Scanner;
public class conditions{
    static int i;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number :");
        i = sc.nextInt();
        if(i > 0){
            System.out.println("Number is positive");
        }
        else{
            System.out.println("Number is negative");
        }
        sc.close();
        
        
        
    }
}
