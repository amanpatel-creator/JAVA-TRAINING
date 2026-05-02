interface Animal {
    void sound();

    default void eat(){
        System.out.println("eating");
    }
    
}
interface Bird extends Animal{
    
    void fly();
    default void sleep(){
        System.out.println("sleeeping");
    }
}

class Sparrow implements Bird{
    public void sound(){
        System.out.println("chirping...");
    }
    public void fly(){
        System.out.println("flying.....");
    }
}
public class interface1 {
    public static void main(String[] args) {
        Bird a=new Sparrow();
        a.sound();
        a.eat();
        a.fly();
        a.sleep();
    }
}
