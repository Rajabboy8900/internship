import java.util.Scanner;

public class A298 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();

        double[] k = new double[n];
        int[] q = new int[n];
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            int x = cin.nextInt();
            int y = cin.nextInt();
            double d;

            if (x == 0) {
                d = 999999.0;
            } else {
                d = (double) y / x;
            }

            int chorak = 0;

            if (x > 0 && y > 0) chorak = 1;
            else if (x < 0 && y > 0) chorak = 2;
            else if (x < 0 && y < 0) chorak = 3;
            else if (x > 0 && y < 0) chorak = 4;
            else if (x == 0 && y > 0) chorak = 5;
            else if (x == 0 && y < 0) chorak = 6;
            else if (y == 0 && x > 0) chorak = 7;
            else if (y == 0 && x < 0) chorak = 8;

            boolean bor = false;
            for (int j = 0; j < cnt; j++) {
                if (k[j] == d && q[j] == chorak) {
                    bor = true;
                    break;
                }
            }

            if (!bor) {
                k[cnt] = d;
                q[cnt] = chorak;
                cnt++;
            }
        }

        System.out.println(cnt);
    }
}
