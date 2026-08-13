import java.util.*;

class AllDigitsCount {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        n = Math.abs(n);

        if (n == 0)
            System.out.println(1);
        else {
            int c = 0;

            while (n > 0) {
                c++;
                n = n / 10;
            }

            System.out.println(c);
        }
    }
}