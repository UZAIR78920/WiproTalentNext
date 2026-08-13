import java.util.*;

class RobotMovement {

    static String move(int x, int y, String pos, String msg) {
        String[] p = pos.split("-");

        int px = Integer.parseInt(p[0]);
        int py = Integer.parseInt(p[1]);
        char d = p[2].charAt(0);

        for (int i = 0; i < msg.length(); i++) {
            char c = msg.charAt(i);

            if (c == 'L') {
                if (d == 'N') d = 'W';
                else if (d == 'W') d = 'S';
                else if (d == 'S') d = 'E';
                else d = 'N';
            }

            else if (c == 'R') {
                if (d == 'N') d = 'E';
                else if (d == 'E') d = 'S';
                else if (d == 'S') d = 'W';
                else d = 'N';
            }

            else if (c == 'M') {
                int nx = px;
                int ny = py;

                if (d == 'N')
                    ny++;
                else if (d == 'S')
                    ny--;
                else if (d == 'E')
                    nx++;
                else
                    nx--;

                if (nx >= 0 && nx <= x && ny >= 0 && ny <= y) {
                    px = nx;
                    py = ny;
                }
                else
                    break;
            }
        }

        return px + "-" + py + "-" + d;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int x = s.nextInt();
        int y = s.nextInt();
        String pos = s.next();
        String msg = s.next();

        System.out.println(move(x, y, pos, msg));
    }
}