//import java.util.Scanner;
//
//public class A125 {
//    public static void main(String[] args) {
//        Scanner cin = new Scanner(System.in);
//
//        int n = cin.nextInt();
//
//        int[][] jadval = new int[n][n];
//
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < n; j++) {
//                jadval[i][j] = cin.nextInt();
//            }
//        }
//
//        int[] colors = new int[n];
//
//        for (int i = 0; i < n; i++) {
//            colors[i] = cin.nextInt();
//        }
//
//        int badBridge = 0;
//
//        for (int i = 0; i < n; i++) {
//            for (int j = i + 1; j < n; j++) {
//                if (jadval[i][j] == 1 && colors[i] != colors[j]) {
//                    badBridge++;
//                }
//            }
//        }
//        System.out.println(badBridge);
//    }
//}
import java.util.Locale;
import java.util.Scanner;

public class A125 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        Locale.setDefault(Locale.CANADA);
        int n = cin.nextInt();
        int x1 = 0;
        int y1 = 0;

        double masofa = 0.0;

        for (int i = 0; i < n; i++) {
            int x2 = cin.nextInt();
            int y2 = cin.nextInt();

            int dx = x2 - x1;
            int dy = y2 - y1;

            masofa += Math.sqrt(dx * dx + dy * dy);

            x1 = x2;
            y1 = y2;
        }
        masofa += Math.sqrt(x1 * x1 + y1 * y1);

        System.out.printf("%.3f", masofa);
    }
}
