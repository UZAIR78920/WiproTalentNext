import java.util.*;

class PrimeRange {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        int b = s.nextInt();
        int c = 0;

        for (int n = a; n <= b; n++) {
            int f = 0;

            for (int i = 1; i <= n; i++) {
                if (n % i == 0)
                    f++;
            }

            if (f == 2)
                c++;
        }

        System.out.println(c);
    }
}