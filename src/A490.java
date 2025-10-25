import java.io.*;
import java.util.*;

public class A490 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        String petya = sc.nextLine();
        String vasya = sc.nextLine();
        sc.close();

        int[] daysInMonth = {31,28,31,30,31,30,31,31,30,31,30,31};

        int d1 = Integer.parseInt(petya.substring(0, 2));
        int m1 = Integer.parseInt(petya.substring(3, 5));
        int y1 = Integer.parseInt(petya.substring(6, 8));
        int fullY1 = 1900 + y1;

        int dayOfYear1 = 0;
        for (int i = 0; i < m1 - 1; i++) dayOfYear1 += daysInMonth[i];
        dayOfYear1 += d1;
        int total1 = (fullY1 - 1993) * 365 + dayOfYear1;

        int d2 = Integer.parseInt(vasya.substring(0, 2));
        int m2 = Integer.parseInt(vasya.substring(3, 5));
        int y2 = Integer.parseInt(vasya.substring(6, 8));
        int fullY2 = 1900 + y2;

        int dayOfYear2 = 0;
        for (int i = 0; i < m2 - 1; i++) dayOfYear2 += daysInMonth[i];
        dayOfYear2 += d2;
        int total2 = (fullY2 - 1993) * 365 + dayOfYear2;

        int diff = total2 - total1;

        System.out.println(diff);
    }
}