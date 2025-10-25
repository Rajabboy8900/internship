import java.util.*;

public class A9 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = cin.nextInt();
        }

        int sumPos = 0;
        for (int x : arr) {
            if (x > 0) sumPos += x;
        }

        int minIndex = 0, maxIndex = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] < arr[minIndex]) minIndex = i;
            if (arr[i] > arr[maxIndex]) maxIndex = i;
        }

        int left = Math.min(minIndex, maxIndex);
        int right = Math.max(minIndex, maxIndex);

        int product = 1;
        for (int i = left + 1; i < right; i++) {
            product *= arr[i];
        }

        System.out.println(sumPos + " " + product);
    }
}
