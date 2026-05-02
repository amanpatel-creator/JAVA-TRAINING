import java.util.Scanner;
public class fabbonacci {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n= sc.nextInt();
        int a=0,b=1;
        System.out.println("fabonacci series"+ n + ":");
        for(int i=0;i<n;i++){
            System.out.println(a+ " ");
            int next=a+b;
            a=b;
            b=next;
        }

    }
    
}
