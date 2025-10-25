import java.util.Scanner;
public class A684 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        String start = cin.next();
        String end = cin.next();

        int start1 = start.charAt(0) - 'a' + 1;
        int start2 = start.charAt(1) - '0';

        int end1 = end.charAt(0) - 'a' + 1;
        int end2 = end.charAt(1) - '0';

        if ((start1 + start2) % 2 != (end1 + end2) % 2) {
            System.out.println("NO");
            return;
        }

        if (end2 <= start2) {
            System.out.println("NO");
            return;
        }

        if (Math.abs(end1 - start1) == Math.abs(end2 - start2)) {
            System.out.println("YES");
            return;
        }

        int dx = Math.abs(end1 - start1);
        int dy = Math.abs(end2 - start2);

        if (dy > dx && ((dy - dx) % 2 == 0)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
