import java.util.*;

class SumEvenOdd {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a = s.nextInt(), b = s.nextInt();

        if ((a + b) % 2 == 0)
            System.out.println("EVEN");
        else
            System.out.println("ODD");
    }
}