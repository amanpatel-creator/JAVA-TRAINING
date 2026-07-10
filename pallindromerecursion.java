public class pallindromerecursion {
    static boolean palindrome(String str, int i) {
        if (i >= str.length() / 2) {
            return true;
        }

        if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
            return false;
        }

        return palindrome(str, i + 1);
    }

    public static void main(String[] args) {
        String str = "madam";

        if (palindrome(str, 0)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
    // static boolean palindrome(String str,int start ,int end){
    //     if(start>=end){
    //         return true;
    //     }
    //     if(str.charAt(start)!=str.charAt(end)){
    //         return false;
    //     }
    //     return palindrome(str, start+1, end-1);
    // }
    // public static void main(String[] args) {
    //     String str= "121" ;
    //     if (palindrome(str, 0, str.length()-1)) {
    //         System.out.println("Pallindrome");
    //     }
    //     else{
    //         System.out.println("Not Pallindrome");
    //     }
    // }
}
