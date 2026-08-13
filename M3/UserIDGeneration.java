import java.util.*;

class UserIDGeneration {

    static String make(String f, String l, int pin, int n) {
        String small, large;

        if (f.length() < l.length()) {
            small = f;
            large = l;
        } else if (l.length() < f.length()) {
            small = l;
            large = f;
        } else {
            if (f.compareTo(l) < 0) {
                small = f;
                large = l;
            } else {
                small = l;
                large = f;
            }
        }

        String p = "" + pin;

        String r = "" + small.charAt(0);
        r += large;
        r += p.charAt(n - 1);
        r += p.charAt(p.length() - n);

        String ans = "";

        for (int i = 0; i < r.length(); i++) {
            char c = r.charAt(i);

            if (c >= 'a' && c <= 'z')
                ans += (char)(c - 32);
            else if (c >= 'A' && c <= 'Z')
                ans += (char)(c + 32);
            else
                ans += c;
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String f = s.next();
        String l = s.next();
        int pin = s.nextInt();
        int n = s.nextInt();

        System.out.println(make(f, l, pin, n));
    }
}