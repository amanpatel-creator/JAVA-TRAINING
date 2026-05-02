abstract class Animal{
    int no_of_legs;
    String name;

   abstract void sound(); //abstract method

   void eat(){ //non abstract method
    System.out.println("Dont disturb me its eating time,,,,");
   }
}
abstract class Bird extends Animal{
   
    abstract void colour();
    void fly(){
        System.out.println("panchi bana udhta firu mst gagan me ...");
    }
}
class Koyal extends Bird{
    void sound(){
        System.out.println("koooo...kooo.kooo");
    }
    void colour(){
        System.out.println("Black beauty");
    }
}
public class abstraction1 {
    public static void main(String[] args) {
     Bird a=new Koyal();
        a.eat();
        a.sound();
        a.fly();
        a.no_of_legs=2;
        System.out.println(a.no_of_legs);
    }
}
