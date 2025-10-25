import java.util.Scanner;

public class A847 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String a = in.next();
        String b = in.next();

        if (a.length() != b.length()) {
            System.out.println("NO");
            return;
        }
        if (a.equals(b)) {
            System.out.println("NO");
            return;
        }
        int[] cnt = new int[26];
        for (int i = 0; i < a.length(); i++) {
            cnt[a.charAt(i) - 'a']++;
            cnt[b.charAt(i) - 'a']--;
        }
        for (int i = 0; i < 26; i++) {
            if (cnt[i] != 0) {
                System.out.println("NO");
                return;
            }
        }

        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) == b.charAt(i)) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }
}