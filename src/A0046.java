//import java.util.Scanner;
//
//public class A0046 {
//    public static void main(String[] args) {
//        Scanner cin = new Scanner(System.in);
//
//        int n = cin.nextInt();
//
//
//        char[] c = {
//          '2', '.', '7', '1', '8', '2', '8', '1', '8', '2', '8', '4', '5', '9', '0', '4', '5', '2', '3', '5', '3','6', '0', '2', '8', '7', '5'
//        };
//
//        if(n == 0){
//            int first = c[0] - '0';
//            int next = c[2] - '0';
//            if (next >= 5) first++;
//            System.out.print(first);
//        }else{
//            for (int i = 0; i < 2; i++) {
//                System.out.print(c[i]);
//            }
//        }
//
//        int next = c[2 + n] - '0';
//        if (next >= 5) {
//            int i = 1 + n;
//            while (i >= 0){
//                if (c[i] == '.') {
//                    i--;
//                    continue;
//                }
//                if (c[i] == '9') {
//                    c[i] = '0';
//                    i--;
//                }else {
//                    c[i]++;
//                    break;
//                }
//                System.out.println();
//            }
//
//        }
//
//
//    }
//}


/// //////////////////////option two/////////////////////////////////


import java.util.Scanner;

public class A0046 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int n = cin.nextInt();

        char[] c = {
                '2', '.', '7', '1', '8', '2', '8', '1', '8', '2',
                '8', '4', '5', '9', '0', '4', '5', '2', '3', '5',
                '3', '6', '0', '2', '8', '7', '5'
        };

        if (n == 0) {
            System.out.print(3);
            return;
        }

        if (2 + n < c.length) {
            int next = c[2 + n] - '0';
            if (next >= 5) {
                int i = 1 + n;
                while (i >= 0) {
                    if (c[i] == '.') {
                        i--;
                        continue;
                    }
                    if (c[i] == '9') {
                        c[i] = '0';
                        i--;
                    } else {
                        c[i]++;
                        break;
                    }
                }
            }
        }


        for (int j = 0; j < 2 + n; j++) {
            System.out.print(c[j]);
        }
    }
}


//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int n = in.nextInt();
//
//        // E sonini belgilar massivi sifatida yozamiz
//        char[] E = {
//            '2','.','7','1','8','2','8','1','8','2',
//            '8','4','5','9','0','4','5','2','3','5',
//            '3','6','0','2','8','7','5'
//        };
//
//        if (n == 0) {
//            // faqat butun qismni chiqaramiz: 2 ni olaymiz va keyingi raqamga qarab yaxlitlaymiz
//            int first = E[0] - '0';   // '2' -> 2
//            int next = E[2] - '0';    // 7
//            if (next >= 5) first++;
//            System.out.println(first);
//        } else {
//            // "2." + n ta raqam chiqaramiz
//            for (int i = 0; i < 2 + n; i++) {
//                System.out.print(E[i]);
//            }
//
//            // (n+1)-chi raqamni ko‘ramiz, yaxlitlash uchun
//            int next = E[2 + n] - '0';
//            if (next >= 5) {
//                int i = 1 + n; // oxirgi raqam indeksi
//                while (i >= 0) {
//                    if (E[i] == '.') {
//                        i--;
//                        continue;
//                    }
//                    if (E[i] == '9') {
//                        E[i] = '0';
//                        i--;
//                    } else {
//                        E[i]++;
//                        break;
//                    }
//                }
//                System.out.println(); // qatorni tugatamiz
//            }
//        }
//    }
//}