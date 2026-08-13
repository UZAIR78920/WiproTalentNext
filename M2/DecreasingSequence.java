import java.util.*;

class DecreasingSequence {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = s.nextInt();

        int count = 0;
        int max = 0;
        int len = 0;

        for (int i = 0; i < n - 1; i++) {
            if (a[i] > a[i + 1]) {
                if (len == 0)
                    count++;

                len++;

                if (len + 1 > max)
                    max = len + 1;
            } else {
                len = 0;
            }
        }

        System.out.println(count);
        System.out.println(max);
    }
}