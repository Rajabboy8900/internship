import java.util.Scanner;

public class A {
    public static void main(String... args) {
        Scanner cin = new Scanner(System.in);
        int N = cin.nextInt();
        cin.nextLine();
        double M = cin.nextDouble();

        if (N == 1) {
            System.out.printf("%.8f", M);
        } else if (N == 2) {
            System.out.printf("%.8f", M / 1000000.0);
        } else if (N == 3) {
            System.out.printf("%.8f", M / 1000.0);
        } else if (N == 4) {
            System.out.printf("%.8f", M * 1000.0);
        } else if (N == 5) {
            System.out.printf("%.8f", M * 100.0);
        }
    }
}