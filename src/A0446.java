import java.util.Scanner;

public class A0446 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int N = cin.nextInt();
        int M = cin.nextInt();

        String[] a = new String[N];
        for (int i = 0; i < N; i++) {
            a[i] = cin.next();
        }

        int[][] c = new int[N][M];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                c[i][j] = cin.nextInt();
            }
        }

        for (int f = 0; f < N; f++) {
            for (int k = 0; k < M; k++) {
                char d = a[f].charAt(k);
                int mask = c[f][k];

                boolean shart =
                        (d == '.') ||
                                (d == 'R' && (mask & 4) != 0) ||
                                (d == 'G' && (mask & 2) != 0) ||
                                (d == 'B' && (mask & 1) != 0);

                if (!shart) {
                    System.out.println("NO");
                    return;
                }
            }
        }

        System.out.println("YES");
    }
}
