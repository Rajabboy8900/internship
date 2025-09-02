import java.util.Scanner;

public class A0482 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int n = cin.nextInt();
        int k = 1;

        while (true) {

            int lenSk = 0;
            for (int i = 1; i <= k; i++) {
                lenSk += String.valueOf(i).length();
            }

            if (n <= lenSk) {
                break;
            } else {
                n -= lenSk;
                k++;
            }
        }

        for (int i = 1; i <= k; i++) {
            String s = String.valueOf(i);
            if (n > s.length()) {
                n -= s.length();
            } else {
                char answer = s.charAt(n - 1);
                System.out.println(answer);
                return;
            }
        }
    }
}
