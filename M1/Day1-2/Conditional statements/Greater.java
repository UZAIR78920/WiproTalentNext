import java.util.*;

class Greater {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a = s.nextInt(), b = s.nextInt();

        if (a > b)
            System.out.println(a);
        else
            System.out.println(b);
    }
}