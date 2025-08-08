//Exapmle for method overloading.
//A single function can perform multiple task is called overloading.
//In this code, a single function name(add) can perform three task(addition,multiplication,3 argument addition)
//if we give same datatype and same argumennt with the same function name and diff task then it will give ambiguity error.
public class Polymorphism {
   float add(float a,float b)
    {
        return a*b;
    }
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
    public static void main(String args[]){
        Polymorphism obj=new Polymorphism();
        System.out.println(obj.add(4.0f,8.7f));
        System.out.println(obj.add(4,5));
        System.out.println(obj.add(3,7,8));
    }
}
