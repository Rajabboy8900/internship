import java.util.Scanner;

public class A0700 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int n = cin.nextInt();
        int v = cin.nextInt();
        int k = cin.nextInt();

        long total = 0;
        boolean empty = false;

        for (int i = 1; i <= n; i++) {
            int eat = (i - 1) * k;
            int qolgan = v - eat;

            if (qolgan <= 0) {
                empty = true;
                qolgan = 0;
            }
            total += qolgan;
        }
        if (empty) System.out.print("NO");
        else System.out.print("YES");
        System.out.println(" "+total);
    }
}
