public class stringbuilder {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("Aman");
        sb.append(" Patel");

        // sb.delete(3,5);
        // sb.reverse();

        // sb.insert(2, "an");
        sb.setCharAt(2,'s');
        sb.replace(2, 4, "an");
        System.out.println(sb);
    }
}
