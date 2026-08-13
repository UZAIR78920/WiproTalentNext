import java.util.*;

class AdditionUsingStrings {
    static String add(String a, String b) {
        int i = a.length() - 1;
        int j = b.length() - 1;
        int c = 0;
        String r = "";

        while (i >= 0 || j >= 0 || c > 0) {
            int x = 0, y = 0;

            if (i >= 0)
                x = a.charAt(i--) - '0';

            if (j >= 0)
                y = b.charAt(j--) - '0';

            int sum = x + y + c;
            r = (sum % 10) + r;
            c = sum / 10;
        }

        return r;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String a = s.next();
        String b = s.next();

        System.out.println(add(a, b));
    }
}