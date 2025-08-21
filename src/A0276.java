import java.util.Scanner;

public class A0276 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int N = cin.nextInt();
        int M = cin.nextInt();

        int q = N / M;
        int r = N % M;

        for (int i = 0; i < M - r; i++) {
            System.out.print(q + " ");
        }

        for (int i = 0; i < r; i++) {
            System.out.print((q + 1) + " ");
        }



    }
}