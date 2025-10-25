import java.util.*;

public class A250 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int down = n;
        while (down > 0) {

            String s = "" + down;
            char a = s.charAt(0);
            char b = 0;
            boolean yes_no = true;

            for (int i = 1; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c != a) {
                    if (b == 0) b = c;
                    else if (c != b) {
                        yes_no = false;
                        break;
                    }
                }
            }
            if (yes_no) break;
            down--;
        }

        int up = n;
        while (true) {
            String s = "" + up;
            char a = s.charAt(0);
            char b = 0;
            boolean yes_no = true;

            for (int i = 1; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c != a) {
                    if (b == 0) b = c;
                    else if (c != b) {
                        yes_no = false;
                        break;
                    }
                }
            }
            if (yes_no) break;
            up++;
        }

        if (n - down <= up - n)
            System.out.println(down);
        else
            System.out.println(up);
    }
}
