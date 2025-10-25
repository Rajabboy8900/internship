import java.util.Scanner;

public class A395 {
    public static void main(String[] args) {
        Scanner I = new Scanner(System.in);
        int n = I.nextInt() , m = I.nextInt();
        int c = 0;
        int i = n;
        for (; i <= m; i++) {
            int s = 1, t = i;
            while (t != 0) {
                s *= t % 10;
                t /= 10;
            }
            if (s != 0 && i % s == 0)
                c++;
        }
        System.out.println(c);
    }
}
