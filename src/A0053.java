import java.util.Scanner;

public class A0053 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int a = cin.nextInt();
        int b = cin.nextInt();

        int red = 0;
        int green = 0;
        int blue = 0;
        int black = 0;


        for (int i = 1; i <= a; i++) {
            for (int j = 1; j <= b; j++) {
                int value = i * j;

                if (value % 5 == 0) {
                    blue++;
                } else if (value % 3 == 0) {
                    green++;
                } else if (value % 2 == 0) {
                    red++;
                } else {
                    black++;
                }
            }
        }
        System.out.println("RED : " + red);
        System.out.println("GREEN : " + green);
        System.out.println("BLUE : " + blue);
        System.out.println("BLACK : " + black);
    }
}
