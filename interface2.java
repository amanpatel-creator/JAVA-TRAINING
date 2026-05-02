interface A{
    public final int rollno=5;
    void show ();

    default void present(){
        System.out.println(" inside A ");
    }
}
interface B{
  // default  void show (){
   // System.out.println("showwwwwww");
  // }


    //default void activity(){
    default void present(){
        System.out.println(" inside B");
    }
}

class C implements A,B{
    public void present(){
        B.super.present();
        A.super.present();
    }
    public void show(){
        System.out.println("showing....");
    }
}

public class interface2 {

    public static void main(String[] args) {
        C c=new C();
        c.show();
       c.present();
        
    }
}