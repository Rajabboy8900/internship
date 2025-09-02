import java.util.Locale;
import java.util.Scanner;

public class A0439 {
    public static void main(String[] args) {
        Locale.setDefault((Locale.CANADA));
        Scanner cin = new Scanner(System.in);

        double n = cin.nextDouble();
        double p = cin.nextDouble();

        double sequential = p / 100.0;
        double parallel = (100 - p) / 100.0;

        double time = sequential + parallel / n;
        double speedUp = 1.0 / time;

        System.out.printf("%.9f",speedUp);
    }
}

