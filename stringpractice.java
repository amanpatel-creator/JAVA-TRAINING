public class stringpractice {
    public static void main(String[] args) {
        // String s1="abc";
        // String s2="abc";
        String s1= new String("abc");
        String s2= new String("abc");

        // for(int i=0;i<s1.length();i++){
        //     System.out.println(s1.charAt(i));
        // }
        
        System.out.println(s1==s2);
        //System.out.println(s1.compareTo(s2));  // positive no first string is greater,, 
       // System.out.println(s2.compareTo(s1));  // negative no first string is smaller,, zero no first string is equal
        //System.out.println(s1.equalsIgnoreCase(s2));
        
    }
}
