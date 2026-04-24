/*
Linked lsit:
Internally uses array
Fastrandom acess
Slow insertion  in middle



Temp = a means 
temp all becomes the a 
temp.next like that means 
the all it becomes is transversal

save next
Reverse link 
Move prev 
Move current






uses nodes
Fast insertions and deletion
 slow random acess

 Linked list:
 Trees,
 Graphs,
 Advanced DSA


 Wha tis linked lsit:
 insert,
 delete,
 transversal
 Memory is continous ,size is fixed , acess O(1)
 Insertion/Deletion Expension

 10->20->30->null
 Head=10
 10.next=20
 20.next=30
 30.next=null

 Always connect before and then delete


*/



// import java.util.ArrayList;
// public class linkedlist1{
//     public static void main (String[] args){
//         ArrayList <String> list= new ArrayList<>();
//         list.add("Rama");
//         list.add("Gopal");
//         list.add("Hari");
//         list.addFirst("start");
//         list.addLast("End");
//         System.out.println(list);
//         list.removeFirst();
//         list.removeLast();
//         System.out.println(list);
//     }
// }


// import java.util.ArrayList;
// public class linkedlist1{
//     public static void main(String[] args){
//         ArrayList <Integer> list =new ArrayList<>();
//         list.add(2);
//         list.add(4);
//         list.add(7);
//         list.add(10);
//         list.remove(0);
//         for(Integer score:list)
//         System.out.println(score);
//     }
// }


// class Node{
//     int data;
//     Node next;
//     Node(int data){
//         this.data=data;
//         this.next=null;
//     }
// }
// class linkedlist1{
//     Node head;
//     void printList(){
//         Node temp = head;
//         while(temp !=null){
//             System.out.print(temp.data + "->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }
//     public static void main(String[] args){
//         linkedlist1 lt = new linkedlist1();
//         lt.head=new Node(10);
//         Node second = new Node(20);
//         Node third = new Node(30);
//         lt.head.next = second;
//         second.next =third;
//         lt.printList();

//     }
// }

// class Node{
//     int data;
//     Node next;
//     Node(int data){
//         this.data=data;
//         this.next =null;
//     }
// }
// class linkedlist1{
//     Node head;
//     void printlist(){
//         Node temp=head;
//         while(temp!=null){
//             System.out.println(temp.data + "->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }
//     public static void main(String[] args){
//         linkedlist1 lt= new linkedlist1();
//         lt.head= new Node(10);
//         Node second = new Node(20);
//         Node third = new Node(30);
//         lt.head.next=second;
//         second.next  = third;
//         lt.printlist();
//     }
// }

// class Node{
//     int data;
//     Node next;
//     Node(int data){
//         this.data = data;
//         this.next = null;
//     }
// class linkedlist1{
//     Node head;
//     void printlist(){
//         Node temp = head;
//         while(temp!=null){
//             System.out.println(next.data+"->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }

// }
// }
// class Node{

//     int data;
//     Node next;
//     Node(int data){
//         this.data = data;
//         this.next = null;
//     }
// }
// class linkedlist1{
//     Node head;
//     void printlist(){

//         Node temp = head;

//         while(temp!=null){
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }

//         System.out.println("null");
//     }

//     public static void main(String[] args){

//         linkedlist1 ls = new linkedlist1();

//         ls.head = new Node(10);

//         Node second = new Node(20);
//         Node third = new Node(30);

//         ls.head.next = second;
//         second.next = third;

//         ls.printlist();
//     }
// }

// class Node{
//     int data;
//     Node next;
//     Node(int data){
//         this.data = data;
//         this.next = null;
//     }
// }
// class linkedlist1{
//     Node head;
//     void printlist(){
//         Node temp = head;
//         while(temp!=null){ 
//         System.out.print(temp.next + "->");
//         temp = temp.next;
// System.out.println("null");
//     }
// } 
//     public static void main(String[] args){
//         linkedlist1 lt = new linkedlist1();
//         lt.head = new Node(10);
//         Node second=new Node(20);
//         Node third  = new Node(30);
//         lt.head.next = second;
//         second.next = third;
//         lt.printlist();
//     }
// }



class Node{

    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class linkedlist1{

    Node head;

    // PRINT
    void printlist(){

        Node temp = head;

        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // INSERT AT BEGINNING
    void insertFirst(int data){

        Node newNode = new Node(data);

        newNode.next = head;

        head = newNode;
    }

    // INSERT AT END
    void insert(int data){

        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            return;
        }

        Node temp = head;

        while(temp.next != null){
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // SEARCH
    void search(int key){

        Node temp = head;
        while(temp != null){

            if(temp.data == key){
                System.out.println("Found");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Not Found");
    }

    // DELETE
    void delete(int key){

        if(head == null){
            return;
        }

        if(head.data == key){
            head = head.next;
            return;
        }

        Node temp = head;

        while(temp.next != null){

            if(temp.next.data == key){
                temp.next = temp.next.next;
                return;
            }

            temp = temp.next;
        }
    }

    // COUNT NODES (Problem 1)
    int countNodes(){

        Node temp = head;

        int count = 0;

        while(temp != null){
            count++;
            temp = temp.next;
        }

        return count;
    }
    // REVERSE LIST (Problem 2)
    void reverse(){

        Node prev = null;
        Node current = head;

        while(current != null){

            Node next = current.next;

            current.next = prev;

            prev = current;

            current = next;
        }

        head = prev;
    }

    public static void main(String[] args){

        linkedlist1 lt = new linkedlist1();

        lt.insert(10);
        lt.insert(20);
        lt.insert(30);
        lt.insert(40);

        lt.printlist();

        lt.insertFirst(5);

        lt.printlist();

        lt.search(20);

        lt.delete(20);

        lt.printlist();

        System.out.println("Count = " + lt.countNodes());

        lt.reverse();

        lt.printlist();
    }
}