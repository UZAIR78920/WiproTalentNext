import java.util.*;

class EncodingThreeStrings {

    static String[] parts(String s) {
        String[] p = new String[3];

        int n = s.length();
        int x = n / 3;

        if (n % 3 == 0) {
            p[0] = s.substring(0, x);
            p[1] = s.substring(x, 2 * x);
            p[2] = s.substring(2 * x);
        }
        else if (n % 3 == 1) {
            p[0] = s.substring(0, x);
            p[1] = s.substring(x, 2 * x + 1);
            p[2] = s.substring(2 * x + 1);
        }
        else {
            p[0] = s.substring(0, x + 1);
            p[1] = s.substring(x + 1, 2 * x + 1);
            p[2] = s.substring(2 * x + 1);
        }

        return p;
    }

    static String change(String s) {
        String r = "";

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c >= 'a' && c <= 'z')
                r += (char)(c - 32);
            else if (c >= 'A' && c <= 'Z')
                r += (char)(c + 32);
            else
                r += c;
        }

        return r;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String a = s.nextLine();
        String b = s.nextLine();
        String c = s.nextLine();

        String[] x = parts(a);
        String[] y = parts(b);
        String[] z = parts(c);

        String o1 = x[0] + y[0] + z[0];
        String o2 = x[1] + y[1] + z[1];
        String o3 = change(x[2] + y[2] + z[2]);

        System.out.println(o1);
        System.out.println(o2);
        System.out.println(o3);
    }
}