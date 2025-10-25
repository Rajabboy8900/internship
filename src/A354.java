import java.util.Scanner;

public class A354 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        long n = cin.nextLong();

        boolean first = true;


        for (int i = 2; (long) i * i <= n; i++) {
            while (n % i == 0) {
                if (!first) System.out.print("*");
                System.out.print(i);
                n /= i;
                first = false;
            }
        }
        if (n > 1) {
            if (!first) System.out.print("*");
            System.out.println(n);
        }
    }
}


