import java.util.*;

class StringWeight {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String a = s.nextLine().toLowerCase();
        int w = 0;

        for (int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);

            if (c >= 'a' && c <= 'z')
                w += c - 'a' + 1;
        }

        System.out.println(w);
    }
}