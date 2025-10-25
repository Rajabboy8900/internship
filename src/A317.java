import java.util.Scanner;

public class A317 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int x = cin.nextInt();
        int y = cin.nextInt();
        int z = cin.nextInt();
        int w = cin.nextInt();

        int cnt = 0;
        for (int i = 0; i*x <= w; i++) {
            for (int j = 0; j*y + i*x <= w; j++) {
                int a = (w - i*x - j*y) / z;
                if ((a*z + i*x + j*y) == w) {
                    cnt++;
                }
            }
        }
        System.out.println(cnt);
    }
}
