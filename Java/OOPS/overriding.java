//Exapmle for method Overriding.
//
//I can create a new one from the existing one is called inheritance.
public class overriding {
    void run(){
        System.out.println("vehicle is running");
    }
}
class bike extends overriding{
    void run(){
        System.out.println("Bike is running safely");
    }
    public static void main(String args[]){
        bike obj1=new bike();
        obj1.run();
        overriding obj2=new overriding();
        obj2.run();
    }
}
