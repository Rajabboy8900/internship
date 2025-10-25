import java.util.Scanner;
public class A676 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        System.out.println(n % 3 == 0 ? 2 : 1);
    }
}
