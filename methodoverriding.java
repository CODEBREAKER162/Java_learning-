/*
*/
class vehicle{
    void start(){
        System.out.println("Vehicle is started");
    }
}
class car extends vehicle{
    @Override
    void start(){
        System.out.println("The vehicle stared.....");
    }
}
public class methodoverriding{
    public static void main(String[] args){
        vehicle v1 = new car();
        vehicle v2 = new vehicle();

        v1.start();
        v2.start();
    }
}