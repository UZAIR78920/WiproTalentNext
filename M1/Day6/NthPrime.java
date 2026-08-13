import java.util.*;

class NthPrime {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int c = 0, num = 1;

        while (c < n) {
            num++;
            int f = 0;

            for (int i = 1; i <= num; i++) {
                if (num % i == 0)
                    f++;
            }

            if (f == 2)
                c++;
        }

        System.out.println(num);
    }
}