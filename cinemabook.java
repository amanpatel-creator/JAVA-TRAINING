import java.util.Scanner;

public class cinemabook {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=9;
        int[] arr = new int[9];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int max = 0;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                count++;
                
            } else if(count!=0){
                max=max<count?count:max;
                count=0;
            }
        }
        max=max<count?count:max;
        System.out.println("Largest family seats: " + max);
    }
}