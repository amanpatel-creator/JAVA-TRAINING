public class pattern5 {
    public static void main(String[] args) {

        int n = 5;          // total rows
        char ch = 'a';

        for (int i = 1; i <= n; i++) {

            if (i % 2 != 0) {
                // Odd rows → single character (centered)
                for (int s = 1; s <= 3; s++) {
                    System.out.print(" ");
                }
                System.out.println(ch++);
            } else {
                // Even rows → 3 characters in zig-zag order
                char first = (char)(ch + 1);
                char second = ch;
                char third = (char)(ch + 2);

                System.out.println(first + " " + second + " " + third);

                ch += 3;
            }
        }
    }
}