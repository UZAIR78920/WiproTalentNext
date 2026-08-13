import java.util.*;

class MostFrequentlyOccurringDigit {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();
        int[] a = new int[n];
        int[] f = new int[10];

        for (int i = 0; i < n; i++) {
            a[i] = s.nextInt();

            int x = Math.abs(a[i]);

            if (x == 0)
                f[0]++;

            while (x > 0) {
                f[x % 10]++;
                x /= 10;
            }
        }

        int ans = 0;

        for (int i = 1; i <= 9; i++) {
            if (f[i] >= f[ans])
                ans = i;
        }

        System.out.println(ans);
    }
}