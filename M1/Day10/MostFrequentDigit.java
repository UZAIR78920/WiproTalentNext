import java.util.*;

class MostFrequentDigit {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String n = s.next();
        int ans = 0, max = 0;

        for (int i = 0; i <= 9; i++) {
            int c = 0;

            for (int j = 0; j < n.length(); j++) {
                if (n.charAt(j) - '0' == i)
                    c++;
            }

            if (c > max) {
                max = c;
                ans = i;
            }
        }

        System.out.println(ans);
    }
}