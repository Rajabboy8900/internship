import java.util.Scanner;

public class A64 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int m = cin.nextInt();
        int[] pos = new int[m];

        int max = 0;
        for (int i = 0; i < m; i++) {
            pos[i] = cin.nextInt();
            if (pos[i] > max) {
                max = pos[i];
            }
        }

        String tubSonlar = "";
        int num = 2;

        while (tubSonlar.length() < max) {
            boolean yes_no = true;
            if (num < 2) {
                yes_no = false;
            } else {
                int numss = 2;

                while (numss * numss <= num) {
                    if (num % numss == 0) {
                        yes_no = false;
                        break;
                    }
                    numss = numss + 1;
                }
            }
            if (yes_no) {
                tubSonlar += num;
            }
            num = num + 1;

        }
        String result = "";
        for (int j = 0; j < m; j = j + 1) {
            int b = pos[j];
            result = result + tubSonlar.charAt(b - 1);
        }

        System.out.println(result);

    }
}

