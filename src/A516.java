import java.util.Scanner;

public class A516 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();

        String s = String.valueOf(n);
        int len = s.length();

        char[] digit = s.toCharArray();

        for (int i = 0; i < len - 1; i++) {
            for (int j = 0; j < len - i - 1; j++) {
                if (digit[j] > digit[j + 1]) {
                    char temp = digit[j];
                    digit[j] = digit[j + 1];
                    digit[j + 1] = temp;
                }
            }
        }

        int num = Integer.parseInt(new String(digit));

        StringBuilder str = new StringBuilder();
        for (int i = len - 1; i >= 0; i--) {
            str.append(digit[i]);
        }

        int num2 = Integer.parseInt(str.toString());

        boolean yes_no = true;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                yes_no = false;
                break;
            }
        }

        boolean yes_no2 = true;
        for (int i = 2; i * i <= num2; i++) {
            if (num2 % i == 0) {
                yes_no2 = false;
                break;
            }
        }

        if (yes_no && yes_no2) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
