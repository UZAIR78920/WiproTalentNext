import java.util.*;

class SimpleEncodedArray {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = s.nextInt();

        b[n - 1] = a[n - 1];

        for (int i = n - 2; i >= 0; i--)
            b[i] = a[i] - b[i + 1];

        int sum = 0;

        for (int i = 0; i < n; i++)
            sum += b[i];

        System.out.println(b[0]);
        System.out.println(sum);
    }
}