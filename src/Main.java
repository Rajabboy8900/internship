import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        long r = sc.nextLong();

        long[][] a = new long[n + 1][m + 1];
        long[][] pref = new long[n + 1][m + 1];

        // Birinchi qatorni o'qish
        for (int j = 1; j <= m; j++) {
            a[1][j] = sc.nextLong() % r;
        }

        // Birinchi qatordan prefix to‘ldiramiz
        for (int j = 1; j <= m; j++) {
            pref[1][j] = (pref[1][j - 1] + a[1][j]) % r;
        }

        // Qolgan qatorlarni hisoblash
        for (int i = 2; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                // Yuqoridagi "uchburchak" yig'indisi
                a[i][j] = pref[i - 1][j] % r;
            }

            // prefix summalarni yangilaymiz
            for (int j = 1; j <= m; j++) {
                pref[i][j] = (pref[i - 1][j] + pref[i][j - 1] - pref[i - 1][j - 1] + a[i][j]) % r;
                if (pref[i][j] < 0) pref[i][j] += r;
            }
        }

        // So‘nggi qatordagi qiymatlarni chiqarish
        for (int j = 1; j <= m; j++) {
            System.out.print(a[n][j] % r + (j == m ? "" : " "));
        }
    }
}









//import java.io.*;
//import java.util.*;
//
//public class Main {
//    public static void main(String[] args) throws IOException {
//        Scanner sc = new Scanner(new File("INPUT.TXT"));
//        int M = sc.nextInt();
//        int N = sc.nextInt();
//        sc.close();
//
//        PrintWriter out = new PrintWriter("OUTPUT.TXT");
//        int found = 0; // nechta tub son topilganini hisoblash
//
//        for (int i = M; i <= N; i++) {
//            if (i < 2) continue; // 1 tub emas
//
//            int cnt = 0;
//            for (int j = 2; j * j <= i; j++) {
//                if (i % j == 0) {
//                    cnt = 1; // bo‘linuvchi topildi
//                    break;
//                }
//            }
//
//            if (cnt == 0) { // hech bo‘linuvchi topilmasa, demak tub
//                out.println(i);
//                found++;
//            }
//        }
//
//        if (found == 0) {
//            out.println("Absent");
//        }
//
//        out.close();
//    }
//}
































