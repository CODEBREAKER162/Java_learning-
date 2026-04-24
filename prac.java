// // // // class prac{
// // // //     public static void main(String[] args){
// // // //        int i =0;
// // // //        while(i<=5){
// // // //         System.out.println(i);
// // // //         i++;

// // // //        }
// // // //     }
// // // // }

// // // // class prac{
// // // //     public static void main(String[] args) {
// // // //         int i = 0;
// // // //         while (i <= 5) {
// // // //             System.out.println(i);
// // // //             i++;
// // // //         }
// // // //     }
// // // // }

// // // // class prac{
// // // //     public static void main(String[] args) {
// // // //         int i =0;
// // // //         do{
// // // //             System.out.println(i);
// // // //             i++;

// // // //         }while(i<=5);
// // // //     }
// // // // }



// // // //Array:

// // // // class prac{
// // // //     public static void main(String[] args){
// // // //         int array[] = {10,20,30};
// // // //         System.out.println(array[0]);
// // // //         System.out.println(array[1]);
        
// // // //     }

// // // // }


// // // //2d
// // // // class prac{
// // // //     public static void main(String[] args){
// // // //         int array[][]={{1,2,3},{2,3,4}};
// // // //         System.out.println(array[0][0]);
        


// // // //     }
// // // // }

// // // // class prac{
// // // //     public static  void main(String[] args){
// // // //         String name = "Java";
// // // //         System.out.println(name);
// // // //         String names = name + "Rock";
// // // //         System.out.println(names);

// // // //     }
// // // // }

// // // // class prac{
// // // //     public static void main(String args[]){
// // // //         StringBuilder name=new StringBuilder("Hello");
// // // //         name.append("World");
// // // //         System.out.println(name);



// // // //     }
// // // // }

// // // // class prac{
// // // //     public static void main(String[] args){
// // // //         StringBuilder sb = new StringBuilder("Hello");
// // // //         String s = sb.toString();
// // // //         sb.append("World");
// // // //         System.out.println("StringBuilder:"+sb);
// // // //         System.out.println("String"+s);
// // // //     }
// // // // }


// // // // class prac{
// // // //     public static void main(String[] args){
// // // //         StringBuilder greet= new StringBuilder("Have");
// // // //         greet.append("a");
// // // //         greet.insert(5,"great day");
// // // //         System.out.println(greet);
// // // //     }
// // // // }

// // // class prac{
// // //     public static void main(String[] args){
// // //         StringBuilder Greet=new StringBuilder("Hello");
// // //         String sb = Greet.toString();
// // //         Greet.append("World");
// // //         System.out.println(Greet);
// // //     }
// // // }

// // class prac{
// //     public static void main(String[] args){
        

// //     }
// // }
 

// //Garbage demo:
// // class prac{
// //     public static void main(String[] args) {
// //     String sb = new String("Hello");
// //     sb =null;
// //     System.out.println("This is the garbageDemo");
    
// //     }
// // }

// class student{
//     String name;
//     int age;
// }
// class prac{
//     public static void main(String[] args){
//         student s1 = new student();
//         s1.age = 23;
//         s1.name = "Rama";
//         System.out.println("Name:"+s1.name);
//         System.out.println("Age:"+ s1.age);
//     } 
// }

// class mobile{
//     String name;
//     int prise;
//     double offer;
// }
// class prac{
//     public static void main(String[] args){
//         mobile m1  = new mobile();
//         mobile m2 = new mobile();
//         m1.name ="Apple";
//         m1.prise =79000;
//         m1.offer = 45.45;
//         m2.name = "Samsunng";
//         m2.prise = 25000;
//         m2.offer = 29.89;
// System.out.println("Brand of the mobile:"+ m1.name);
// System.out.println("Prise of the mobile:"+m1.prise);
// System.out.println("Offer available on the particular mobile:"+m1.offer);
// System.out.println("--------------------------------------");
// System.out.println("Brand of mobile:"+m2.name);
// System.out.println("Prise of the mobile :"+ m2.prise);
// System.out.println("Offer available on the mobile:"+m2.offer);
        
//     }
// }

// Unused objects
// ✔ Heap vs Stack (intro)
// Class & Object
// ✔ Multiple objects from same class
// ✔ Constructors
// ✔ Parameterized constructor
// ✔ Constructor overloading 
// ✔ this keyword




//  ***IMP:even after we take two objects like m1 and m2 in same class 
//if we  set m1 = m2 so the object will be not used 

/*
    ***IMP:
    Heap memory:Used for the objects  ,instance variables 
     Charectorstics:
     Shared memory all threads 
     slower the snak
     manage the garbage collector

     Reference variable -> Stack
     Actual object ->heap

*/


//constructor:
// class student{
//     String name;
//     int roll_num;

//     student(){
//         name = "unknown";
//         roll_num = 0;
//     }

//     student(String n, int r) {
//         this.name = n;
//         this.roll_num = r;
//     }
// }
// class prac{
//     public static void main(String[] args) {
//         student s1 = new student();
//         student s2 = new student("Rama", 22);

//         System.out.println(s1.name + " " + s1.roll_num);
//         System.out.println(s2.name + " " + s2.roll_num);
//     }
// }



// class student{
//     String name;
//     int roll;
//     student(){
//         name = "unknown";
//         roll = 0;
//     }
//     student(String n,int r){
//        this. name = n;
//         this.roll = r;
//     }
// }
// class prac{
//     public static void main(String[] args){
//         student s1 = new student("Rama",23);
//         student s2 = new student("Laxshman",33);
// System.out.println(s1.name+" "+s1.roll);
// System.out.println(s2.name+" "+s2.roll);

//     }
// }

//Constructing overloading means having more constructors like string unknown 
//s ,r etc...,
//this should be used for the variable of the object

// class laptop{
//     String name;
//     int price;
//     int year ;
//     double discount;

// }
// class prac{
//     public static void main(String[] args){
//         laptop s1 = new laptop();
//         laptop s2 = new laptop();
//         s1.name = "MAC";
//         s1.price = 120000;
//         s1.year = null;
//         s1.discount= 20.44;
//         s2.name = "HP";
//         s2.price = 60000;
//         s2.year = 2026;
//         s2.discount = 34.44;
// System.out.println("NAME: "+ s1.name );
// System.out.println("Cost :" + s1.price);
// System.out.println("Year of manufacturisation: " + s1.year);
// System.out.println("Discount on particular LAPTOP " + s1.discount + "%");
// System.out.println("-----------------------------------------------");
// System.out.println("NAME: "+ s2.name );
// System.out.println("Cost :" + s2.price);
// System.out.println("Year of manufacturisation:" + s2.year);
// System.out.println("Discount on particular LAPTOP " + s2.discount + "%");


//    }

// }




// class laptop {
//     String name;
//     int price;
//     int year;
//     double discount;

//     // Parameterized Constructor
//     laptop(String name, int price, int year, double discount) {
//         this.name = name;
//         this.price = price;
//         this.year = year;
//         this.discount = discount;
//     }

//     // Method to display details
//     void display() {
//         System.out.println("NAME: " + this.name);
//         System.out.println("Cost: " + this.price);
//         System.out.println("Year of manufacturisation: " + this.year);
//         System.out.println("Discount on particular LAPTOP " + this.discount + "%");
//         System.out.println("-----------------------------------------------");
//     }
// }

// class prac {
//     public static void main(String[] args) {

//         laptop s1 = new laptop("MAC", 120000, 2026, 20.44);
//         laptop s2 = new laptop("HP", 60000, 2026, 34.44);

//         s1.display();
//         s2.display();
//     }
// }




//THIS IN THE PRO STYLE 

// class student{
//     String name;
//     int roll;
//     double fee_paid;
// student(String name  , int roll , double fee_paid ){
//     this.name= name;
//     this.roll = roll;
//     this.fee_paid =fee_paid;
// }
// void display(){
//     System.out.println("The student name:" + this.name);
//     System.out.println("Roll number:" + this.roll);
//     System.out.println("Fee_paid:" + this.fee_paid);
// }
// }
// class prac{
//     public static void main(String[] args){
//         student s1  = new student("Rama",23,200000.23);
//         student s2 = new student("Sita",24,20000.43);
//         s1.display();
//         s2.display();
//     }
// }
 

class Person {
    String name;
    Integer age;   // Wrapper class (can store null)

    Person(String name, Integer age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);

        if (age == null) {
            System.out.println("Age: Not provided");
        } else {
            System.out.println("Age: " + age);
        }

        System.out.println("-------------------");
    }
}

class Main {
    public static void main(String[] args) {

        Person p1 = new Person("Ravi", 25);
        Person p2 = new Person("Anita", null);  // null value passed

        p1.display();
        p2.display();
    }
}



