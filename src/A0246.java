import java.util.Scanner;

public class A0246 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int N = cin.nextInt();
        int[] b = new int[N];

        for (int i = 0; i < N; i++) {
            b[i] = cin.nextInt();
        }


         int currentLength = 0;

        for (int i = 0; i < N - 1; i++) {
            if (b[i + 1] != b[i] + 1) {
                currentLength++;
            }
        }
        System.out.println(currentLength);
    }
}

























































