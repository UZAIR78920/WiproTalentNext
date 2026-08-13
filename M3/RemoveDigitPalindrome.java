import java.util.*;

class RemoveDigitPalindrome {

    static boolean pal(String s) {
        int i = 0, j = s.length() - 1;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j))
                return false;

            i++;
            j--;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String n = s.next();
        int ans = -1;

        if (!pal(n)) {
            for (int i = 0; i < n.length(); i++) {
                String x = n.substring(0, i) + n.substring(i + 1);

                if (pal(x)) {
                    ans = n.charAt(i) - '0';
                    break;
                }
            }
        }

        System.out.println(ans);
    }
}