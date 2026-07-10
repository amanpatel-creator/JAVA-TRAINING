public class recursion {
    static void numbers(int n){                     // initialize
        if (n==0) {                                 // condition
            return;
        }
        n--;                                        // updation
        numbers(n);

        if(n%2==0){
            System.out.println(n);
        }
    }
    public static void main(String[] args) {
        numbers(20);
    }
}
