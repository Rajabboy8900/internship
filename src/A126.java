import java.util.Scanner;

public class A126 {
    public static void main(String[] args) {
        Scanner c = new Scanner(System.in);
        int n = c.nextInt();
        int[][] a = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = c.nextInt();
            }
        }
        int m = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    if (i != j && j != k && i != k) {
                        int s = a[i][j] + a[j][k] + a[k][i];
                        if (s < m) {
                            m = s;
                        }
                    }
                }
            }
        }
        System.out.print(m);
    }
}
