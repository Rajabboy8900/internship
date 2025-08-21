import java.util.Scanner;

public class A0493 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int N = cin.nextInt();
        int M = cin.nextInt();

        cin.nextLine();

        char[][] maydon = new char[N][M];
        for (int i = 0; i < N; i++) {
            maydon[i] = cin.nextLine().toCharArray();
        }

        int joylarSoni = 0;

        int[] dx = {0, 0, -1, 1};
        int[] dy = {-1, 1, 0, 0};

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (maydon[i][j] == '.') {
                    boolean mosi = true;

                    for (int k = 0; k < 4; k++) {
                        int yangiN = i + dx[k];
                        int yangiM = j + dy[k];

                        if (yangiN >= 0 && yangiN < N && yangiM >= 0 && yangiM < M) {
                            if (maydon[yangiN][yangiM] == '*') {
                                mosi = false;
                                break;
                            }
                        }
                    }
                    if (mosi)  joylarSoni++;
                }
            }
        }
        System.out.println(joylarSoni);
    }
}
