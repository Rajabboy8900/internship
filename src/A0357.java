import java.math.BigInteger;
import java.util.Scanner;

public class A0357 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String a = cin.next();

        long sum1 = 0;
        long sum2 = 0;

        for (int i = 0; i < a.length(); i++) {
            int digit = a.charAt(i) - '0';
            if ((i + 1) % 2 == 1) {
                sum1 += digit;
            } else {
                sum2 += digit;
            }
        }

        long diff = (sum1 - sum2);

        if (diff % 11 == 0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}