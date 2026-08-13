import java.util.*;

class NonRepeatedDigitsCount {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = Math.abs(s.nextInt());
        int c = 0;

        for (int i = 0; i <= 9; i++) {
            int t = n, x = 0;

            while (t > 0) {
                if (t % 10 == i)
                    x++;
                t = t / 10;
            }

            if (x == 1)
                c++;
        }

        if (n == 0)
            c = 1;

        System.out.println(c);
    }
}