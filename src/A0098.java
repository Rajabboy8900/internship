import java.util.Scanner;

public class A0098 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int n = cin.nextInt();
        int[] a = new int[n];


        for (int i = 0; i < n; i++) {
            a[i] = cin.nextInt();
        }

        int left = 0;
        int right = n - 1;

        int sum1 = 0;
        int sum2 = 0;

        boolean turnFirst = true;

        while (left <= right) {
            int val;
            if (a[left] >= a[right]) {
                val = a[left];
                left++;
            } else {
                val = a[right];
                right--;
            }
            if (turnFirst) sum1 += val;
            else sum2 += val;

            turnFirst = !turnFirst;
        }

        System.out.println(sum1 + ":" + sum2);
    }
}