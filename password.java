import java.util.Scanner;
import java.util.*;
static String passwordstrength(String pass){
    boolean haslength=false;
    boolean hasUpper=false;
    boolean hasDigit=false;
    boolean hasChar=false;
    boolean hasSpechar=false;

    if(pass.length()>=8){
        haslength=true;
    for(char c: pass.toCharArray()){
            if (Character.isDigit(c)) {
                hasDigit=true;
            }
            else if(Character.isUpperCase(c)){
                hasUpper=true;
            }
     else{
                hasSpechar=true;
            }
            
        }
        if(hasDigit && hasUpper && hasSpechar && haslength){
        return "Strong";
    }
    else{
        return "week";
    }
    }
}
    
public class password {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();


        String ans= passwordstrength(s);
       System.out.println(ans);
        
    }
    
}
