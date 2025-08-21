import java.util.ArrayList;
import java.util.Scanner;

public class A0694 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int N = cin.nextInt();
        int max = 1;
        int min = 31;

        for (int i = 0; i < N; i++) {
            int A = cin.nextInt();
            int B = cin.nextInt();

            if (A > max) {
                max = A;
            }
            if (B < min) {
                min = B;
            }
        }
        if (min >= max) {
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}