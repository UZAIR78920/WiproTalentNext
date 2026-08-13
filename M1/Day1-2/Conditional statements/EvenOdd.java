import java.util.*;

class EvenOdd {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

        if (n % 2 == 0)
            System.out.println("EVEN");
        else
            System.out.println("ODD");
    }
}