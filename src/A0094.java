import java.util.Scanner;

public class A0094 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int N = cin.nextInt(); // Kesilyanla
        int M = cin.nextInt(); // BOshlari soni
        int K = cin.nextInt(); // qayta o'syan


        if (M <= N) {
            System.out.println(1);
            return;
        }

        if (N <= K) {
            System.out.println("NO");
            return;
        }

        int C = (M - N + (N - K - 1)) / (N - K) + 1;

        System.out.println(C);
    }
}