import java.util.Scanner;
public class A277 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        String result = "";

        if (a != 0) {
            result += a;
        }

        if (b != 0) {
            if (b > 0 && result.length() > 0) {
                result += "+";
            }

            if (b < 0) {
                result += "-";
            }

            int absB = Math.abs(b);
            if (absB != 1) {
                result += absB;
            }

            result += "x";
        }

        if (c != 0) {
            if (c > 0 && result.length() > 0) {
                result += "+";
            }

            if (c < 0) {
                result += "-";
            }

            int absC = Math.abs(c);
            if (absC != 1) {
                result += absC;
            }

            result += "y";
        }

        if (result.length() == 0) {
            result = "0";
        }

        System.out.println(result);
    }
}
