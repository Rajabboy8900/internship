//import java.util.Scanner;
//
//public class Second_largest {
//    public static void main(String[] args) {
//        Scanner cin = new Scanner(System.in);
//
//        int n = cin.nextInt();
//        int[] arr = new int[n];
//
//        for (int i = 0; i < n; i++) {
//            arr[i] = cin.nextInt();
//        }
//
//        int first = 0;
//        int second = 0;
//
//        for (int i = 0; i < n; i++) {
//            if (arr[i] > first) {
//                second = first;
//                first = arr[i];
//            } else if (arr[i] > second && arr[i] < first) {
//                second = arr[i];
//            }
//        }
//
//        System.out.println(second);
//
//    }
//}
////class Solution {
////    public int secondLargest(int[] arr) {
////        if (arr.length < 2) return -1;
////
////        int first = Integer.MIN_VALUE;
////        int second = Integer.MIN_VALUE;
////
////        for (int num : arr) {
////            if (num > first) {
////                second = first;
////                first = num;
////            } else if (num > second && num < first) {
////                second = num;
////            }
////        }
////
////        return (second == Integer.MIN_VALUE) ? -1 : second;
////    }
////}
///// //////////////////////////////////////
////class Solution {
////    void pushZerosToEnd(int[] arr) {
////        int n = arr.length;
////        int index = 0;
////
////        for (int i = 0; i < n; i++) {
////            if (arr[i] != 0) {
////                arr[index] = arr[i];
////                index++;
////            }
////        }
////
////        while (index < n) {
////            arr[index] = 0;
////            index++;
////        }
////    }
////}
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//




import java.io.*;
import java.util.*;

public class Second_largest {
    public static void main(String[] args) throws Exception {
        Scanner cin = new Scanner(System.in);

        int n = cin.nextInt();
        int[] p = new int[n];
        for (int i = 0; i < n; i++) {
            p[i] = cin.nextInt();
        }

        int minVal = p[0];
        for (int i = 1; i < n; i++) {
            if (p[i] < minVal) {
                minVal = p[i];
            }
        }

        int[] best = null;
        for (int start = 0; start < n; start++) {
            if (p[start] == minVal) {
                int[] cur = new int[n];
                for (int i = 0; i < n; i++) {
                    cur[i] = p[(start + i) % n];
                }

                if (best == null || isLess(cur, best)) {
                    best = cur;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(best[i]);
        }
        System.out.println();
    }

    private static boolean isLess(int[] a, int[] b) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] < b[i]) return true;
            if (a[i] > b[i]) return false;
        }
        return false;
    }
}





























