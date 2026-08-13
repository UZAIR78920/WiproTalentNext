import java.util.*;

class ExactMultiple {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int m = s.nextInt();

        if (n % m == 0)
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}