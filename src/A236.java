import java.util.Scanner;

public class A236 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = cin.nextInt();
        }

        for (int a : nums) {
            int bestBase = 2;
            String bestStr = "";
            int minHard = Integer.MAX_VALUE;

            for (int base = 2; base <= 36; base++) {
                String b = Integer.toString(a, base).toUpperCase();

                boolean[] used = new boolean[36];
                int uniq = 0;
                for (char c : b.toCharArray()) {
                    int idx;
                    if (c >= '0' && c <= '9') {
                        idx = c - '0';
                    } else {
                        idx = c - 'A' + 10;
                    }
                    if (!used[idx]) {
                        used[idx] = true;
                        uniq++;
                    }
                }

                int hard = b.length() + uniq;

                if (hard < minHard || (hard == minHard && base < bestBase)) {
                    minHard = hard;
                    bestBase = base;
                    bestStr = b;
                }
            }
            System.out.println(bestBase + " " + bestStr);
        }
    }
}

































































































































//        option Two

//        String digits = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
//
//        for (int i = 0; i < n; i++) {
//            int number = cin.nextInt();
//
//            int min_hard = Integer.MAX_VALUE;
//            int best = 2;
//            String bestOne = "";
//
//            for (int base = 2; base <= 36; base++) {
//                int temp = number;
//                String now = "";
//
//                if (temp == 0) {
//                    now = "0";
//                } else {
//                    while (temp > 0) {
//                        int remainder = temp % base;
//                        now = digits.charAt(remainder) + now;
//                        temp /= base;
//                    }
//                }
//
//                int length = now.length();
//                boolean[] used = new boolean[36];
//                int uniqeCnt = 0;
//
//                for (int k = 0; k < length; k++) {
//                    char chr = now.charAt(k);
//                    int index = digits.indexOf(chr);
//                    System.out.print(chr+" ");
//
//                    if (!used[index]) {
//                        used[index] = true;
//                        uniqeCnt++;
//                    }
//                }
//                System.out.println();
//
//                int complexity = length + uniqeCnt;
//                if (complexity < min_hard || (complexity == min_hard && base < best)) {
//                    min_hard = complexity;
//                    best = base;
//                    bestOne = now;
//                }
//            }
//            System.out.println(best + " " + bestOne);

