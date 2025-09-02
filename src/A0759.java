import java.util.Arrays;
import java.util.Scanner;

public class A0759 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int N = cin.nextInt();
        int M = cin.nextInt();

        int[] a = new int[N];

        for (int i = 0; i < N; i++) {
            a[i] = cin.nextInt();
        }

        Arrays.sort(a);

        int sum = 0;
        int count = 1;

        for (int i = N - 1; i >= 0 && count <= M; i--) {
            if (a[i] > 0) {
                sum += a[i];
                count++;
            } else {
                break;
            }
        }
        System.out.println(sum);
    }
}
