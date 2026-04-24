import java.util.Scanner;
public class arthematic_operation{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of a:");
        int a = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the digit of b:");
        int b = sc.nextInt();
        int sum = a + b;
        int diff = a - b;
        int mul = a * b;
        int div = a /b;
        System.out.println(" This is Mathematical operations of digit " + a +  " and " + b + "ADDITION "  + sum + " SUBSTRACTION " + diff + "MULTIPLICATION " + mul + " DIVISION " + div );
        sc.close();       
        



        



        
    }
}