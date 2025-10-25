import java.util.*;
import java.io.*;
public class A207 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.CANADA);
        Scanner i = new Scanner(System.in);
        int n = i.nextInt();
        double x = 0, y = 0;
        double d = Math.sqrt(2) / 2;
        for (int b = 0; b < n; b++) {
            int m = i.nextInt();
            int s = i.nextInt();
            if (m == 1) {
                y += s;
            } else if (m == 2) {
                x += d * s;
                y += d * s;
            } else if (m == 3) {
                x += s;
            } else if (m == 4) {
                x += d * s;
                y -= d * s;
            } else if (m == 5) {
                y -= s;
            } else if (m == 6) {
                x -= d * s;
                y -= d * s;
            } else if (m == 7) {
                x -= s;
            } else if (m == 8) {
                x -= d * s;
                y += d * s;
            }
        }
        System.out.printf("%.3f %.3f", x, y);
    }
}