import java.util.Scanner;

public class A491 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String s = cin.next();

        if (!palindrom(s)) {
            System.out.println(s);
            return;
        }

        boolean yes_no = true;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(0)) {
                yes_no = false;
                break;
            }
        }

        if (yes_no) {
            System.out.println("NO SOLUTION");
        } else {
            System.out.println(s.substring(1));
        }
    }

    private static boolean palindrom(String str) {
        int l = 0, r = str.length() - 1;
        while (l < r) {
            if (str.charAt(l) != str.charAt(r))
                return false;
            l++;
            r--;
        }
        return true;
    }
}
