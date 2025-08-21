import java.util.*;

public class A706 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        double R = cin.nextDouble();
        double X = cin.nextDouble();
        double Y = cin.nextDouble();

        double dist;
        if (X == 0) {
            dist = 0.0;
        } else {
            double mirrorY = 2 * R - Y;
            double hitX = R / (mirrorY / X);
            dist = Math.abs(hitX);
        }

        System.out.printf(Locale.US, "%.2f\n", dist);
    }
}
