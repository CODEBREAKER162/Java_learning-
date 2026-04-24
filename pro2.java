import java.util.Scanner;
abstract class Cash {
    abstract void pay(double amount);
    void received() {
        System.out.println("Payment is successful");
    }
}
class CreditCard extends Cash {
    @Override
    void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Credit Card");
    }
}
class UPI extends Cash {
    @Override
    void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}
class NetBanking extends Cash {
    @Override
    void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using NetBanking");
    }
}
public class pro2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your 4-digit User ID: ");
        int id = sc.nextInt();

        if (id < 1000 || id > 9999) {
            System.out.println("Invalid User ID! Must be 4 digits.");
            return;   
        }
        System.out.println("User ID Verified ");
        System.out.println("\nChoose Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.println("3. NetBanking");
        int choice = sc.nextInt();
        Cash payment;   
        switch (choice) {
            case 1:
                payment = new CreditCard();
                break;
            case 2:
                payment = new UPI();
                break;
            case 3:
                payment = new NetBanking();
                break;
            default:
                System.out.println("Invalid payment choice!");
                return;
        }
        System.out.print("Enter amount to pay: ");
        double amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        payment.pay(amount);
        payment.received();
        sc.close();
    }
}
