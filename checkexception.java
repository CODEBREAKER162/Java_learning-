/*
CheckException:
Checka t compier time 
must handel using try catch  or throw
if no thandel compile handeler


*/
import java.io.FileNotFoundException;//We import because filereader is inside
import java.io.FileReader;
public class checkexception{
    public static void main(String[] args)throws FileNotFoundException{
        FileReader file = new FileReader("checkexception");
        /*
        FileReader = class type
        File = class type
        new  creates objects
        checkexception = file name
        */
        System.out.println("File opened sucessfully.....");
    }
}
//If error ,im not handelling send to JVM
//Throw action and Throws warning

/*CheckException:
Checked at compile time
Must handel using try -catch or thros 
if not handeled compile error

Example:
ioException
Sql Exception
File not found exception


Unchacked Exception:
check at runtime
handling is optional
if not handel program crashes

Ex:
ArithemeticException
NullPointerException
ArrayIndexOutOFBoundException
*/



