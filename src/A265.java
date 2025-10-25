import java.util.Scanner;

public class A265 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int n = cin.nextInt();
        boolean[][] board = new boolean[9][9];

        int[] x = new int[n];
        int[] y = new int[n];

        for (int i = 0; i < n; i++) {
            x[i] = cin.nextInt();
            y[i] = cin.nextInt();
            board[x[i]][y[i]] = true;
        }

        int peremetr = 0;
        for (int i = 0; i < n; i++) {
            int a = x[i];
            int b = y[i];
            int p = 4;

            if (a > 1 && board[a - 1][b]) p--;
            if (a < 8 && board[a + 1][b]) p--;
            if (b > 1 && board[a][b - 1]) p--;
            if (b < 8 && board[a][b + 1]) p--;

            peremetr += p;
        }
        System.out.println(peremetr);
    }
}
