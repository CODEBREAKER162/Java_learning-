// class this1 {
//     void display() {
//         System.out.println("Hello");
//     }

//     void show() {
//         this.display(); 
//     }
// }

class this1{
    void go(){
        System.out.println("Hello");
    }
    void show(){
        this.go();
    }
}
public class demo{
    public static void main(String[] args){
        this1 t = new this1();
        t.show();
    }
}
