import java.util.ArrayList;
import java.util.Scanner;
class library{
    ArrayList <String> books = new ArrayList<>();
    void addbook(String book){
        books.add(book);
        System.out.println("Book is added successfully...");

    }
    void removebook(String book){
        if(books.contains(book)){
            System.out.println("Removed book successfully...");
        }
        else{
            System.out.println("The book is not available.");
        }
    }
    void displaybooks(){
        System.out.println("Library books");
        for(String b :books){
            System.out.println(b);
        }
    }
    void searchbooks(String book){
        if(books.contains(book)){
            System.out.println("The book is found ");
        }
        else{
            System.out.println("The book  is not found :");
        }

    }
 }
 public class Libraryproject1{
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         String books[] = {"C","C++","Java","JavaScript","Html-Css","React.js","Node.js","Python","C#"};
         System.out.println("Name of the book you want:");
         String name =sc.nextLine();
    }
 }

