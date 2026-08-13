import java.util.*;

class NambiarNumber {

    static String make(String s) {
        String r = "";
        int i = 0;

        while (i < s.length()) {
            int d = s.charAt(i) - '0';
            int sum = d;
            int odd = d % 2;

            i++;

            while (i < s.length() && sum % 2 == odd) {
                sum += s.charAt(i) - '0';
                i++;
            }

            r += sum;
        }

        return r;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String n = s.next();
        System.out.println(make(n));
    }
}