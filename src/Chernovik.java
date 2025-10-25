//import java.util.Scanner;
//
//public class A712 {
//    public static void main(String[] args) {
//        Scanner cin = new Scanner(System.in);
//        long w = cin.nextLong();   // diplom eni
//        long h = cin.nextLong();   // diplom bo‘yi
//        long n = cin.nextLong();   // diplomlar soni
//
//        long left = 0;
//        long right = Math.max(w, h) * n;  // maksimal doska tomoni
//
//        while (left + 1 < right) {
//            long mid = (left + right) / 2;
//
//            // nechta diplom joylasha oladi
//            long count = (mid / w) * (mid / h);
//
//            if (count >= n) {
//                right = mid;  // joylashadi -> kichikroq sinaymiz
//            } else {
//                left = mid;   // joylashmaydi -> kattaroq kerak
//            }
//        }
//
//        System.out.println(right);
//    }
//}