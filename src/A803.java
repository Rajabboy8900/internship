//import java.util.Scanner;
//public class A803 {
//    public static void main(String[] args) {
//        Scanner cin = new Scanner(System.in);
//
//        int a = cin.nextInt();
//        int b = cin.nextInt();
//        int k = cin.nextInt();
//
//        int division = a % b;
//        int k_digit = 0;
//
//        for (int i = 0; i < k; i++) {
//            division *= 10;
//            k_digit = division / b;
//            division %=      b;
//        }
//        System.out.println(k_digit);
//    }
//}

import java.util.Scanner;
public class A803 {
    public static void main(String[] args) {
        Scanner c = new Scanner(System.in);
        int m = c.nextInt();
        int r = 0;
        while (m > 0) {
            r = r * 2 + (m % 2);
            m /= 2;
        }
        System.out.print(r);
    }
}