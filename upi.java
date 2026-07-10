sinterface Upi{
    default void payment(){
        System.out.println("Payment done by UPi");
    }
    
}
interface Creditcard{
    default void payment(){
        System.out.println("Payment done");
    }
    
}

public class upi {
    public static void main(String[] args) {
        
    }
}
