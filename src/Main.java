//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner cin = new Scanner(System.in);
//
//        int n = cin.nextInt();
//        double a = cin.nextDouble();
//
//        double p = a;
//        String result = "";
//
//        for (int i = 1; i <= n; i++) {
//            result += String.format("%.2f", p);
//            if (i < n) {
//                result += " ";
//            }
//            p *= a;
//        }
//
//        System.out.println(result + 1);
//    }
//}





//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        double a = sc.nextDouble();
//
//        double sum = 1.0;
//        double pow = 1.0;
//
//        for (int i = 1; i <= n; i++) {
//            pow *= a;
//            sum += pow;
//        }
//
//        System.out.printf("%.2f", sum);
//    }
////}
//import java.util.Scanner;
//import java.math.BigInteger;
//import java.math.BigDecimal;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        BigInteger s = BigInteger.ONE;
//        BigInteger count = BigInteger.ZERO;
//
//        for (int i = 1; i <= n; i++) {
//            s = s.multiply(BigInteger.valueOf(i));
//            count = count.add(s);
//        }
//
//        BigDecimal result = new BigDecimal(count);
//        System.out.printf("%.2f", result);
//    }
//}
//
//import java.io.*;
//import java.util.*;
//
//public class Main {
//    public static void main(String[] args) throws Exception {
//        Scanner sc = new Scanner(new File("INPUT.TXT"));
//        long N = sc.nextLong();
//        long M = sc.nextLong();
//        sc.close();
//
//        // N+1 = 2^k bo'lishini tekshirish
//        long K = N + 1;
//        long p = 1;
//        while (p < K) p *= 2;   // p = 2^k ko‘rinishida bo‘ladi
//
//        PrintWriter out = new PrintWriter("OUTPUT.TXT");
//        if (p == K && K <= N + M) {
//            out.println(K);
//        } else {
//            out.println("NO");
//        }
//        out.close();
//    }
//}
//
//
//
//
//
//
//
//
