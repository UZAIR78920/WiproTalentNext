import java.util.*;

class PalindromePossible {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String n = s.next();
        int c = 0;

        for (int i = 0; i <= 9; i++) {
            int x = 0;

            for (int j = 0; j < n.length(); j++) {
                if (n.charAt(j) - '0' == i)
                    x++;
            }

            if (x % 2 != 0)
                c++;
        }

        if (c <= 1)
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}