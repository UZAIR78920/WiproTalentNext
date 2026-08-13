import java.util.*;

class StringPalindrome {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String a = s.nextLine();
        String r = "";

        for (int i = a.length() - 1; i >= 0; i--)
            r += a.charAt(i);

        if (a.equals(r))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}