import java.util.*;

class FindStringCode {
    static int code(String s) {
        String[] w = s.split(" ");
        String ans = "";

        for (int k = 0; k < w.length; k++) {
            int sum = 0;

            for (int i = 0; i < w[k].length() / 2; i++) {
                int a = w[k].charAt(i) - 'A' + 1;
                int b = w[k].charAt(w[k].length() - 1 - i) - 'A' + 1;

                if (a > b)
                    sum += a - b;
                else
                    sum += b - a;
            }

            if (w[k].length() % 2 != 0)
                sum += w[k].charAt(w[k].length() / 2) - 'A' + 1;

            ans += sum;
        }

        return Integer.parseInt(ans);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String a = s.nextLine().toUpperCase();

        System.out.println(code(a));
    }
}