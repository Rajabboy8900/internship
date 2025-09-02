import java.util.Scanner;

import java.util.Scanner;

public class A0519 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String n = cin.next();
        char[] a = n.toCharArray();

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) {
                    char t = a[i];
                    a[i] = a[j];
                    a[j] = t;
                }
            }
        }

        StringBuilder min = new StringBuilder(new String(a));

        if (min.charAt(0) == '0') {
            for (int i = 1; i < min.length(); i++) {
                if (min.charAt(i) != '0') {
                    char t = min.charAt(0);
                    min.setCharAt(0, min.charAt(i));
                    min.setCharAt(i, t);
                    break;
                }
            }
        }

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] < a[j]) {
                    char t = a[i];
                    a[i] = a[j];
                    a[j] = t;
                }
            }
        }
        System.out.println(min+" "+ new String(a));
    }
}
