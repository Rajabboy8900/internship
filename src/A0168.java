import java.util.Scanner;

public class A0168 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int n = cin.nextInt();

        String str = String.valueOf(n);
        String value = "";
        int sum = 1;

        while (value.indexOf(str) == -1) {
            value += sum;
            sum++;
        }
        int pozitsiya = value.indexOf(str);
        System.out.println(pozitsiya + 1);
    }
}