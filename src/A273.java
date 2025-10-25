import java.util.Scanner;
public class A273 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String n = in.nextLine();
        if (n.length() < 3) {
            System.out.println(0);
            return;
        }
        boolean[] y = new boolean[1000];
        for (int i = 0; i < n.length(); i++) {
            for (int j = i + 1; j < n.length(); j++) {
                for (int k = j + 1; k < n.length(); k++) {
                    int a = n.charAt(i) - '0';
                    int b = n.charAt(j) - '0';
                    int c = n.charAt(k) - '0';
                    if (a == 0) continue;
                    int nm = a * 100 + b * 10 + c;
                    y[nm] = true;
                }
            }
        }
        int cnt = 0;
        for (int i = 100; i < 1000; i++) {
            if (y[i]) cnt++;
        }
        System.out.print(cnt);
    }
}