//import java.util.Scanner;
//
//public class A0775 {
//    public static void main(String[] args) {
//        Scanner cin = new Scanner(System.in);
//
//        long n = cin.nextLong();
//        long m = cin.nextLong();
//
//        long k = n + 1;
//        long p = 1;
//
//        while (p < k) {
//            p *= 2;
//        }
//
//        if (p == k && k <= n + m) {
//            System.out.println(k);
//        } else {
//            System.out.println("NO");
//        }
//    }
//}


/// //////////////////////////////////////////////


import java.math.BigInteger;
import java.util.Scanner;

public class A0775 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        BigInteger n = cin.nextBigInteger();
        BigInteger m = cin.nextBigInteger();

        BigInteger k = n.add(BigInteger.ONE);
        BigInteger p = BigInteger.ONE;

        while (p.compareTo(k) < 0) {
            p = p.multiply(BigInteger.valueOf(2));
        }

        if (p.equals(k) && k.compareTo(n.add(m)) <= 0) {
            System.out.println(k);
        } else {
            System.out.println("NO");
        }
    }
}