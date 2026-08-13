import java.util.*;

class UniqueDigitsCount {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = Math.abs(s.nextInt());
        int c = 0;

        for (int i = 0; i <= 9; i++) {
            int t = n;
            boolean found = false;

            while (t > 0) {
                if (t % 10 == i) {
                    found = true;
                    break;
                }
                t = t / 10;
            }

            if (found)
                c++;
        }

        if (n == 0)
            c = 1;

        System.out.println(c);
    }
}