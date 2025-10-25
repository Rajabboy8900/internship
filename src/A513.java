import java.util.Scanner;

public class A513 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();

        int result = (int) (Math.pow(2, n) - n -1);

        System.out.println(result);



    }
}
