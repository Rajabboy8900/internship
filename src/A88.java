import java.util.Scanner;

public class A88 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        int s = n * n;
        int[][] a = new int[s][s];
        for (int i = 0; i < s; i++) {
            for (int j = 0; j < s; j++) {
                a[i][j] = cin.nextInt();
            }
        }
        boolean y_n = true;
        for (int i = 0; i < s; i++) {
            boolean[] k = new boolean[s + 1];
            for (int j = 0; j < s; j++) {
                int x = a[i][j];
                if (x < 1 || x > s || k[x]) {
                    y_n = false;
                    break;
                }
                k[x] = true;
            }
            if (!y_n) break;
        }
        if (y_n) {
            for (int j = 0; j < s; j++) {
                boolean[] k = new boolean[s + 1];
                for (int i = 0; i < s; i++) {
                    int x = a[i][j];
                    if (x < 1 || x > s || k[x]) {
                        y_n = false;
                        break;
                    }
                    k[x] = true;
                }
                if (!y_n) break;
            }
        }
        if (y_n) {
            for (int c = 0; c < s; c += n) {
                for (int m = 0; m < s; m += n) {
                    boolean[] k = new boolean[s + 1];
                    for (int i = c; i < c + n; i++) {
                        for (int j = m; j < m + n; j++) {
                            int x = a[i][j];
                            if (x < 1 || x > s || k[x]) {
                                y_n = false;
                                break;
                            }
                            k[x] = true;
                        }
                        if (!y_n) break;
                    }
                    if (!y_n) break;
                }
                if (!y_n) break;
            }
        }
        if (y_n) System.out.println("Correct");
        else System.out.println("Incorrect");
    }
}
