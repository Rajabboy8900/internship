import java.util.Locale;
import java.util.Scanner;

public class A876 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.CANADA);

        Scanner cin = new Scanner(System.in);
        double a = cin.nextDouble();
        double b = cin.nextDouble();
        double r = cin.nextDouble();

        double n = Math.sqrt(a * a + b * b);

        double y = (r * b) / n;
        double x = (r * a) / n;

        double max = x * a + y * b;

        System.out.printf("%.12f", (max));
        System.out.println();
        System.out.printf("%.12f ", (x));
        System.out.printf("%.12f", (y));
    }
}
