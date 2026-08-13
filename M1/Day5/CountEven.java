import java.util.*;

class CountEven {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int c = 0;

        for (int i = 1; i <= 5; i++) {
            int n = s.nextInt();
            if (n % 2 == 0)
                c++;
        }

        System.out.println(c);
    }
}