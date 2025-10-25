//import java.util.*;
//public class A712 {
//    public static void main(String[] args) {
//        Scanner cin = new Scanner(System.in);
//        long w = cin.nextLong();
//        long h = cin.nextLong();
//        long n = cin.nextLong();
//        long m = Long.MAX_VALUE;
//        long x = 0;
//
//        while (x * x < n) {
//            x++;
//            long y = (n - 1) / x + 1;
//
//            long o1 = Math.max(w * x, h * y);
//            long o2 = Math.max(w * y, h * x);
//
//            m = Math.min(m, Math.min(o1, o2));
//        }
//        System.out.print(m);
//    }
//}
import java.util.Scanner;

public class A712 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        String time = cin.next();

        int hours = (time.charAt(0) - '0') * 10 + (time.charAt(1) -  '0');
        int minute = (time.charAt(3) - '0') * 10 + (time.charAt(4) - '0');

        while (true) {
            minute++;
            if (minute == 60) {
                minute = 0;
                hours++;
                if (hours == 24) {
                    hours = 0;
                }
            }

            int h1 = hours / 10;
            int h2 = hours % 10;
            int m1 = minute / 10;
            int m2 = minute % 10;

            if (h1 == m2 && h2 == m1) {
                System.out.print(h1);
                System.out.print(h2);
                System.out.print(":");
                System.out.print(m1);
                System.out.print(m2);
                break;
            }
        }
    }
}
