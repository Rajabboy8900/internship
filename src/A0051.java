import java.util.Scanner;

public class A0051 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int n = cin.nextInt();
        String undovv = cin.next();
        int k = undovv.length();

            int natija = 1;

        for (int X = n; X > 0; X-= k) {
            natija *= X;
        }
        System.out.println(natija);
    }
}
