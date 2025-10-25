//import java.util.Scanner;
//
//public class A667 {
//    public static void main(String[] args) {
//        Scanner cin = new Scanner(System.in);
//
//        int n = cin.nextInt();
//        int m = cin.nextInt();
//        int k = cin.nextInt();
//
//        int ans = 0;
//        boolean poss = false;
//
//        for (int i = 0; i <= m / 2; i++) {
//            if (i * (k - 2) < n) continue;
//            int kattaa = m - 2 * i;
//            int avtobuslar = i;
//            int People = kattaa + n - i * (k - 2);
//            if (People > 0) {
//                avtobuslar += (People + k - 1) / k;
//            }
//            ans = avtobuslar;
//            poss = true;
//            break;
//        }
//        System.out.println(poss ? ans : 0);
//    }
//}
//








//import java.util.Scanner;
//
//import static java.lang.Integer.parseInt;
//
//public class acmp_457 {
//    private static int reverse_num (Integer num) {
//        String str_num = String.valueOf(num);
//        char[] char_num = str_num.toCharArray();
//        int len = str_num.length();
//        for (int i = 0; i < len; i++) {
//            for (int j = i + 1; j < len; j++) {
//                int a = (char_num[i] - '0');
//                int b = (char_num[j] - '0');
//                if (a < b) {
//                    char temp = char_num[i];
//                    char_num[i] = char_num[j];
//                    char_num[j] = temp;
//                }
//            }
//        }
//        String x = new String(char_num);
//        int result = parseInt(x);
//        if (result > 99 && result < 1000) result *= 10;
//        else if (result > 9 && result < 100) result *= 100;
//        else if (result < 10) result *= 1000;
//        return result;
//    }
//
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int num = in.nextInt();
//        int sorted_n = sorted_num(num);
//        int reversed_n = (reverse_num(num));
//        int count = 0;
//        int temp = 0;
//        if ((reversed_n - sorted_n) != 0 && num != 6174) {
//
//            while (temp != 6174) {
//                temp = reversed_n - sorted_n;
//                sorted_n = sorted_num(temp);
//                reversed_n = reverse_num(temp);
//                count++;
//            }
//            System.out.print((temp) + "\n" + count);
//        } else System.out.print(6174 +"\n" + count);
//    }
//private static int sorted_num (Integer num) {
//    String str_num = String.valueOf(num);
//    char[] char_num = str_num.toCharArray();
//    int len = str_num.length();
//    for (int i = 0; i < len; i++) {
//        for (int j = i + 1; j < len; j++) {
//            int a = (char_num[i] - '0');
//            int b = (char_num[j] - '0');
//            if (a > b) {
//                char temp = char_num[i];
//                char_num[i] = char_num[j];
//                char_num[j] = temp;
//            }
//        }
//    } String x = new String(char_num);
//    return parseInt(x);
//    }
//}










