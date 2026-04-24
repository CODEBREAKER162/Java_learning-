import java.util.Scanner;
public class student_details{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("Enter your age:");
        int num = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Enter your favorite game:");
        String game = sc.nextLine();
        System.out.println("My name is " + name + ", age is " +  num +  "and my favorite game is " + game  );
        sc.close();
//After using nextInt(), nextDouble(), etc., you must clear the buffer by adding:
//sc.nextLine();
    }
}