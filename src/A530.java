
import java.util.*;

public class A530 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int w = cin.nextInt(), h = cin.nextInt();
        String[] a = new String[h];
        String[] b = new String[h];
        for (int i = 0; i < 1; i++) {
            for (int j = 0; j < h; j++) {
                a[j] = cin.next();
            }
            for (int j = 0; j < h; j++) {
                b[j] = cin.next();
            }
        }

        String default_graphics = cin.next();

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                char x = a[i].charAt(j);
                char y = b[i].charAt(j);
                if (x == '0' && y == '0') System.out.print(default_graphics.charAt(0));
                else if (x == '0' && y == '1') System.out.print(default_graphics.charAt(1));
                else if (x == '1' && y == '0') System.out.print(default_graphics.charAt(2));
                else System.out.print(default_graphics.charAt(3));
            }
            System.out.println();
        }
    }
}
