import java.util.Scanner;

public class A0322 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String a = cin.nextLine();
        int b = a.length();

        int c1 = 1, c2 = 1;


        for (int i = 1; i <= b; i++) {
            if (i == c1) {
                System.out.print(a.charAt(i - 1));
                int temp = c1 + c2;
                c2 = c1;
                c1 = temp;
            }
        }
    }
}