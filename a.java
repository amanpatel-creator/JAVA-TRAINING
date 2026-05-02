public class a {
    public static void main(String[] args){
        int i=15;
        if(i%5==0){
            System.out.println("multiples of 5");
        }
        else if(i%3==0){
            System.out.println();
        }
        else if(i%5==0 || i%3==0){
            System.out.println("multiples of 3 and 5");
        }
        else{
            System.out.println("bad number");
        }
    }
    
}
