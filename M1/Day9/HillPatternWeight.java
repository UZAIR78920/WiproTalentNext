import java.util.*;

class HillPatternWeight {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int w = 0;

        for (int i = 1; i <= n; i++)
            w += i * i;

        System.out.println(w);
    }
}