public class pattern3 {
    public static void main(String[] args) {
        int i,j;
        int n=4;
        for(i=n;i>=1;i--){
            for(int k=1;k<=n-i;k++){
           
            System.out.print(" ");
        }
         for(j=1;j<=2*i-1;j++){
               
                System.out.print("*");
                
            }
            System.out.println();
        }
    }
    
}
