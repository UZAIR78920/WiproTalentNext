import java.util.*;

class SecondWordUpper {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String a = s.nextLine();
        String[] w = a.split(" ");

        if (w.length > 1)
            System.out.println(w[1].toUpperCase());
    }
}