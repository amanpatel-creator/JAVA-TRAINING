import java.util.ArrayList;
import java.util.Scanner;


public class sumtillzero {
    public static void main(String[] args) {
        ArrayList<Integer> lst=new ArrayList<>();
        Scanner sc =new Scanner(System.in);

        int ele=sc.nextInt();
        while(ele!=0){
            lst.add(ele);
            ele=sc.nextInt();
        }

        System.out.println("Printing");
        // for(int i:lst){
        //     System.out.println(i);
        // }

        System.out.println(lst get());
    }
    
}
