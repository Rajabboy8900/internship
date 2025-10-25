import java.util.*;

public class A922 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner in = new Scanner(System.in);

        double t1 = in.nextDouble();
        double t2 = in.nextDouble();
        double s1 = in.nextDouble();
        double s2 = in.nextDouble();
        double s = in.nextDouble();

        if (s1 <= s2 && !(s1>= s)) {
            System.out.println("NO");
            return;
        }

        double distance = 0;
        double time = 0;

        while (true) {
            if (distance + s1 >= s) {
                double need = s - distance;
                time += need * (t1 / s1);
                System.out.printf("%.2f", time);
                return;
            }

            distance += s1;
            time += t1;

            distance -= s2;
            time += t2;

            if (distance < 0) {
                distance = 0;
            }
        }
    }
}
