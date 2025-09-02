import java.util.Scanner;

public class A0085 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int N = cin.nextInt();
        int M = cin.nextInt();

        int n = gcd(N, M);
        for (int i = 0; i < n; i++) {
            System.out.print('1');
        }
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int c = a % b;
            a = b;
            b = c;
        }
        return a;
    }
}