import java.util.Scanner;

public class A794 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int a = cin.nextInt();
        int b = cin.nextInt();
        int c = cin.nextInt();

        int red = Math.min(b, c - 1);
        int white = b / c;
         int count = a * (red + white);
        System.out.println(count);
    }
}
