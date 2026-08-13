import java.util.*;

class GetCodeThroughStrings {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String a = s.nextLine();
        String[] w = a.split(" ");
        int n = 0;

        for (int i = 0; i < w.length; i++)
            n += w[i].length();

        while (n >= 10) {
            int sum = 0;

            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }

            n = sum;
        }

        System.out.println(n);
    }
}