import java.util.*;

class GenerateSeries {
    static int series(int a, int b, int c, int n) {
        int x = a;

        for (int i = 1; i < n; i++) {
            if (i % 2 == 1)
                x += b - a;
            else
                x += c - b;

            int t = a;
            a = b;
            b = c;
            c = x;
        }

        return x;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();
        int n = s.nextInt();

        System.out.println(series(a, b, c, n));
    }
}