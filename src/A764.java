import java.util.Objects;
import java.util.Scanner;

public class A764 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();

        Double[] k = new Double[n];
        int[] count1234 = new int[n];

        int max = 0;

        for (int i = 0; i < n; i++) {
            int x = cin.nextInt();
            int y = cin.nextInt();

            if (x < 0) {
                x = -x;
                y = -y;
            } else if (x == 0 && y < 0) {
                y = -y;
            } else {
                x = -x;
            }

            if (x == 0) {
                k[i] = 999999.0;
            } else {
                k[i] = (double) y / x;
            }

            if (x > 0 && y > 0) {
                count1234[i] = 1;
            } else if (x < 0 && y > 0) {
                count1234[i] = 2;
            } else if (x > 0 && y < 0) {
                count1234[i] = 3;
            } else {
                count1234[i] = 4;
            }
        }

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (Objects.equals(k[i], k[j]) && count1234[i] == count1234[j]) {
                    count++;
                }
                if (count > max) {
                    max = count;
                }
            }
        }
        System.out.println(max);
    }
}
