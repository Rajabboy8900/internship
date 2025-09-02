import java.util.Scanner;

public class A0900 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int n = cin.nextInt();

        int x = n / 24;

        int p = 13 * x;
        int v = 4 * x;
        int k = 7 * x;

        System.out.println(p+" "+v+" "+k);
    }
}
