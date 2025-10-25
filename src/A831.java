import java.util.Scanner;

public class A831 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int a = cin.nextInt();
        int b = cin.nextInt();

        int bestNum = -1;
        int bestSum = -1;

        for (int i = a; i <= b; i++) {

            if (i < 2) continue;
            boolean yes_no = true;

            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    yes_no = false;
                    break;
                }
            }

            if (yes_no) {
                int temp = i;
                int sum = 0;

                while (temp > 0) {
                    sum += temp % 10;
                    temp /= 10;
                }

                if (sum > bestSum || (sum == bestSum && i > bestNum)) {
                    bestSum = sum;
                    bestNum = i;
                }
            }
        }

        System.out.println(bestNum);
    }
}
