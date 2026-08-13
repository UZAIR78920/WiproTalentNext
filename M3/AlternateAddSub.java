import java.util.*;

class AlternateAddSub {
    static int calc(int n, int type) {
        int r = n;

        for (int i = n - 1, j = 0; i >= 1; i--, j++) {
            if (type == 1) {
                if (j % 2 == 0)
                    r += i;
                else
                    r -= i;
            } else {
                if (j % 2 == 0)
                    r -= i;
                else
                    r += i;
            }
        }

        return r;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();
        int type = s.nextInt();

        System.out.println(calc(n, type));
    }
}