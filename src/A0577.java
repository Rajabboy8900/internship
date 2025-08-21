import java.util.Scanner;

public class A0577 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int N = cin.nextInt();
        int M = cin.nextInt();


        int[] count = new int[10];

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= M; j++) {
                int p = i * j;

                while (p > 0) {
                    count[p % 10]++;
                    p /= 10;
                }
            }
        }

        for (int a = 0; a <= 9; a++) {
            System.out.println(count[a]);
        }
    }
}
