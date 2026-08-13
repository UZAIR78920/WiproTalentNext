import java.util.*;

class SumOfPowersOfDigits {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String n = s.next();
        int sum = 0;

        for (int i = 0; i < n.length(); i++) {
            int a = n.charAt(i) - '0';
            int b = 0;

            if (i < n.length() - 1)
                b = n.charAt(i + 1);

            int p = 1;

            for (int j = 1; j <= b; j++)
                p *= a;

            sum += p;
        }

        System.out.println(sum);
    }
}