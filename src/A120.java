import java.util.Scanner;

public class A120 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int n = cin.nextInt();
        int m = cin.nextInt();

        int[][] main_table = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                main_table[i][j] = cin.nextInt();
            }
        }

        int[] qator = new int[m];
        qator[0] = main_table[0][0];

        for (int i = 1; i < m; i++) {
            qator[i] = qator[i - 1] + main_table[0][i];
        }

        for (int i = 1; i < n; i++) {
            int[] current_qator = new int[m];

            current_qator[0] = qator[0] + main_table[i][0];
            for (int j = 1; j < m; j++) {
                current_qator[j] = Math.min(current_qator[j - 1],qator[j]) + main_table[i][j];
            }
            qator = current_qator;
        }
        System.out.println(qator[m - 1]);
    }
}
