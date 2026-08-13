import java.util.*;

class FindPassword {
    static boolean stable(int n) {
        int[] f = new int[10];

        while (n > 0) {
            f[n % 10]++;
            n /= 10;
        }

        int x = 0;

        for (int i = 0; i < 10; i++) {
            if (f[i] > 0) {
                if (x == 0)
                    x = f[i];
                else if (f[i] != x)
                    return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int sum = 0;

        for (int i = 1; i <= 5; i++) {
            int n = s.nextInt();

            if (stable(n))
                sum += n;
            else
                sum -= n;
        }

        System.out.println(sum);
    }
}