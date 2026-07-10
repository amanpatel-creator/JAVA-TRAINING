public class reverserecursion {
    static void reverse(String s,int n){
        if(s.length()==0||n==0){
            return;
        }
        
        reverse(s.substring(1));
        System.out.println(s.charAt(0));
        System.out.print(n%10);
        reverse(s,n/10);

    }
    public static void main(String[] args) {
        reverse("hello",12345);
    }
}
