/*
File handeling :
Store data permenently 
Read data from  files
Write data to files
Save program output

Java input/output package(I/O):
File Writer :Write file
File Reader: Read File 
Buffer Write:Fast write
Buffer read : Fast reader 




*/

//File writer :
// import java.io.FileWriter;
// public class filehandeling1{
//     public static void main(String[] args){
//         try{
//             FileWriter fw = new FileWriter("Text.txt");
//             fw.write("Hello World");
//             fw.close();
//             System.out.println("The file written sucessfully .....");
//         }catch(Exception e){
//             System.out.println(e);
//         }
//     }

// }

import java.io.FileReader;

public class filehandeling1 {
    public static void main(String[] args) {

        try {
            FileReader fr = new FileReader("test.txt");

            int i;

            while((i = fr.read()) != -1){
                System.out.print((char)i);
            }

            fr.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}