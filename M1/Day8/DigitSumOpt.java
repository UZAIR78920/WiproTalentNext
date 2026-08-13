import java.util.*;

class DigitSumOpt {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = Math.abs(s.nextInt());
        int e = 0, o = 0;

        while (n > 0) {
            int d = n % 10;

            if (d % 2 == 0)
                e += d;
            else
                o += d;

            n /= 10;
        }

        System.out.println("Even: " + e);
        System.out.println("Odd: " + o);
    }
}