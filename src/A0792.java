import java.util.Scanner;

public class A0792 {
    static int sumDigits(int N, int P) {
        int sum = 0;
        while (N > 0) {
            sum += N % P;
            N /= P;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int N1 = cin.nextInt();
        int P1 = cin.nextInt();

        int N2 = cin.nextInt();
        int P2 = cin.nextInt();

        int koeff1 = sumDigits(N1, P1);
        int koeff2 = sumDigits(N2, P2);

        if (koeff1 == koeff2) {
            System.out.println(koeff1);
        } else {
            System.out.println(0);
        }

    }
}















