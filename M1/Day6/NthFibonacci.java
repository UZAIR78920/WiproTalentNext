import java.util.*;

class NthFibonacci {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int a = 0, b = 1, c = 0;

        for (int i = 1; i < n; i++) {
            c = a + b;
            a = b;
            b = c;
        }

        if (n == 1)
            System.out.println(0);
        else
            System.out.println(b);
    }
}