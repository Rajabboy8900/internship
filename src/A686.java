import java.util.Arrays;
import java.util.Scanner;

public class A686 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = cin.nextInt();
        }

        Arrays.sort(arr);

        int[] res = new int[n];
        int left = 0;
        int right = n - 1;

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                res[left++] = arr[i];
            } else {
                res[right--] = arr[i];
            }
        }

        StringBuilder build = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) build.append(' ');
            build.append(res[i]);
        }
        System.out.println(build.toString());
    }
}
