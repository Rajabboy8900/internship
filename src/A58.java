import java.util.Scanner;

public class A58 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int t = cin.nextInt();
        for (int b = 0; b < t; b++) {
            int n = cin.nextInt();
            int m = cin.nextInt();
            int[][] arr = new int[n][m];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    arr[i][j] = cin.nextInt();
                }
            }
            boolean yes_no = true;

            if (n >= 2 && m >= 2) {
                for (int i = 0; i < n - 1; i++) {
                    for (int j = 0; j < m - 1; j++) {
                        int num  = arr[i][j];
                        if (arr[i + 1][j] == num && arr[i][j + 1] == num && arr[i + 1][j + 1] == num) {
                            yes_no = false;
                            break;
                        }
                    }
                }
            }
            System.out.println(yes_no ? "YES" : "NO");
        }
    }
}
