//import java.util.*;
//
//public class A0048 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String n = sc.next();
//        char[] length = n.toCharArray();
//        int len = length.length;
//        int sumN = 0;
//
//        for (int i = 0; i < n.length(); i++) {
//            sumN += n.charAt(i) - '0';
//        }
//
//        if (sum1 < sumN) {
//            System.out.println(1);
//        } else if (sum1 > sumN) {
//            System.out.println(n);
//        } else {
//            System.out.println(n);
//        }
//    }
//}


/// /////////////////////////////////////////////////




//import java.util.*;
//
//public class A0048 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String n = sc.next();
//        char[] b = n.toCharArray();
//        int length = b.length;
//        String sumN = "1";
//
//        for (int i = length - 1; i != 0; i--) {
//            if (b[i] == '0') {
//                sumN += "0";
//            }else break;
//        }
//        System.out.println(sumN);
//    }
//}