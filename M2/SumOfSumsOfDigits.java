import java.util.*;

class SumOfSumsOfDigits {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String n = s.next();
        int sum = 0;

        for (int i = 0; i < n.length(); i++) {
            for (int j = i; j < n.length(); j++)
                sum += n.charAt(j) - '0';
        }

        System.out.println(sum);
    }
}