/*
Encapsulation:
Encapsulation means binding data and method together 
and restrict direct acess to data private

*/

// class student{
//     private String name;
//     private int age;
//     public void setname(String n){
//         name = n;
//     }
//     public String getname(){
//         return name;

//     }
//     public void setage(int a){
//         age = a;
//     }
//     public int getage(){
//         return age;
//     }
// }
// public class encapsulation{
//     public static void main(String[] args){
//         student s = new student();
//         s.setname("Rama"); 
//         s.setage(19);
// System.out.println("This is the name: " + s.getname());
// System.out.println("This is the age :" + s.getage());

//     }
// }
//Using private to conform that age should not be empty and 
//age should not be negative using if 
//setname()is starter method 
//getname calls getter method 
//return returns the value pf privaye variable 
//s.getname()--> returns value stored in name 

// class bank{
//     private int balance;
//     public void setbalance(int b){
//         if(b>0){
//             balance = b;
//         }
//     }
//     public int getbalance(){
//         return balance;
//     } 

// }
// public class encapsulation{
//     public static void main(String[] args){
//         bank b = new bank();
//         b.setbalance(1200);
// System.out.println("This is the balance:" + b.getbalance());



//     }
// }
//prinntln should have get not set 


// class ATM{
//     private String name;
//     private int id;
//     private int password;
//     public void setname(String n){
//         name = n;
//     }
//     public String getname(){
//         return name;
//     }
//     public void setid(int i){
//         if(i >0){
//             id = i;
//         }
//     }
//     public int getid(){
//         return id;
//     }
//     public void setpassword(int p){
//         if(p>0){
//             password= p;
//         }
//     }
//     public int getpassword(){
//         return password;

//     }
// }
// public class encapsulation{
//     public static void main(String[] args) {
//         ATM b = new ATM();
//         b.setname("Rama");
//         b.setid(1234);
//         b.setpassword(5678);
// System.out.println(b.getname());
// System.out.println(b.getid());
// System.out.println(b.getpassword());

//     }
// }


// class ATM {

//     private String name;
//     private int id;        // must be 5 digits
//     private int password;  // must be 4 digits

//     public void setName(String n){
//         name = n;
//     }

//     public String getName(){
//         return name;
//     }

//     // ID must be exactly 5 digits
//     public void setId(int i){
//         if(i >= 10000 && i <= 99999){
//             id = i;
//         } else {
//             System.out.println("Invalid ID! Must be 5 digits.");
//         }
//     }

//     public int getId(){
//         return id;
//     }

//     // Password must be exactly 4 digits
//     public void setPassword(int p){
//         if(p >= 1000 && p <= 9999){
//             password = p;
//         } else {
//             System.out.println("Invalid Password! Must be 4 digits.");
//         }
//     }

//     // No getPassword() for security
// }

// public class encapsulation {
//     public static void main(String[] args) {

//         ATM b = new ATM();

//         b.setName("Rama");

//         b.setId(12345);      // valid
//         b.setPassword(5678); // valid

//         System.out.println("Name: " + b.getName());
//         System.out.println("ID: " + b.getId());

//         // Try invalid values
//         b.setId(123);        // invalid
//         b.setPassword(99);   // invalid
//     }
// }



import java.util.Scanner;

class ATM {

    private String name;
    private int id;        // 5 digits
    private int password;  // 4 digits

    public void setName(String n){
        name = n;
    }

    public String getName(){
        return name;
    }

    public boolean setId(int i){
        if(i >= 10000 && i <= 99999){
            id = i;
            return true;
        } else {
            return false;
        }
    }

    public boolean setPassword(int p){
        if(p >= 1000 && p <= 9999){
            password = p;
            return true;
        } else {
            return false;
        }
    }

    public int getId(){
        return id;
    }
}

public class encapsulation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATM user = new ATM();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        user.setName(name);

        System.out.print("Enter 5-digit ID: ");
        int id = sc.nextInt();

        if(!user.setId(id)){
            System.out.println("Invalid ID! Must be exactly 5 digits.");
            return;
        }

        System.out.print("Enter 4-digit Password: ");
        int pass = sc.nextInt();

        if(!user.setPassword(pass)){
            System.out.println("Invalid Password! Must be exactly 4 digits.");
            return;
        }

        System.out.println("Account Created Successfully!");
        System.out.println("Welcome " + user.getName());
        System.out.println("Your ID: " + user.getId());

        sc.close();
    }
}


