import java.util.*;

class CountEvenOdd {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int e = 0, o = 0;

        for (int i = 1; i <= 5; i++) {
            int n = s.nextInt();

            if (n % 2 == 0)
                e++;
            else
                o++;
        }

        System.out.println("Even: " + e);
        System.out.println("Odd: " + o);
    }
}