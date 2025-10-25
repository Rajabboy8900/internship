import java.util.Arrays;
import java.util.Scanner;

public class A449 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int l = cin.nextInt();
        int n = cin.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = cin.nextInt();
        }

        Arrays.sort(arr);

        int count = 1;
        int right_current = arr[0] + l;

        for (int i = 1; i < n; i++) {
            int left = arr[i] - l;

            if (left > right_current) {
                count++;
                right_current = arr[i] + l;
            } else {
                if (arr[i] + l < right_current) {
                    right_current = arr[i] + l;
                }
            }
        }

        System.out.println(count);
    }
}
