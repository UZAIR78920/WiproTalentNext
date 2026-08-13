import java.util.*;

class CreatePIN {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int a = s.nextInt();
        int b = s.nextInt();
        int g = s.nextInt();

        int p = (a % 10) * 100 + (b % 10) * 10 + (g % 10);

        System.out.println(p);
    }
}