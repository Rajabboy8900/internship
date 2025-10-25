import java.util.Scanner;

public class A303 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        String str = cin.next();
        int leng = str.length();

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < leng; i++) {
            int sum = 0;
            int belgiKetmaKetligi = 1;

            for (int j = 0; j < leng; j++) {
                if (i == j) continue;
                int digit = str.charAt(j) - '0';
                sum += belgiKetmaKetligi * digit;
                belgiKetmaKetligi *= -1;
            }

            if (maxSum < sum) {
                maxSum = sum;
            }
        }
        System.out.println(maxSum);
    }
}
