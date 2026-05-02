public class recur {
   static void recur (int a) {
    if(a>5){
        return;
    }
    //System.out.println(a);
        a++; //updation statement
        recur(a);
        System.out.println(a);
   }
   public static void main(String[] args) {
       recur(1) ;//initialization

    }
}
