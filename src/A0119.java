import java.io.*;
import java.util.*;

public class A0119 {
    public static void main(String[] args) throws Exception {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        int[][] times = new int[n][3];

        for (int i = 0; i < n; i++) {
            times[i][0] = cin.nextInt();
            times[i][1] = cin.nextInt();
            times[i][2] = cin.nextInt();
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (compare(times[j], times[j + 1]) > 0) {
                    int[] temp = times[j];
                    times[j] = times[j + 1];
                    times[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.println(times[i][0] + " " + times[i][1] + " " + times[i][2]);
            ;
        }
    }

    private static int compare(int[] a, int[] b) {
        if (a[0] != b[0])
            return a[0] - b[0];
        if (a[1] != b[1])
            return a[1] - b[1];
        return a[2] - b[2];
    }
}
