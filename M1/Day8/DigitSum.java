import java.util.*;

class DigitSum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = Math.abs(s.nextInt());
        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }

        System.out.println(sum);
    }
}