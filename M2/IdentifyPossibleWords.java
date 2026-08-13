import java.util.*;

class IdentifyPossibleWords {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        String a = s.next().toUpperCase();
        String b = s.next().toUpperCase();

        String[] w = b.split(":");
        String ans = "";

        int pos = a.indexOf('_');

        for (int i = 0; i < w.length; i++) {
            if (w[i].length() != a.length())
                continue;

            boolean ok = true;

            for (int j = 0; j < a.length(); j++) {
                if (a.charAt(j) != '_' && a.charAt(j) != w[i].charAt(j)) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                if (!ans.equals(""))
                    ans += ":";

                ans += w[i];
            }
        }

        if (ans.equals(""))
            ans = "ERROR-009";

        System.out.println(ans);
    }
}