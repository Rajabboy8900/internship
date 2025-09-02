import java.util.Scanner;

public class A0296 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int N = cin.nextInt();

        int five = -1;
        int three = -1;

        for (int a = N / 5; a >= 0; a--) {

            int danQolgani5 = N - 5 * a;
            if (danQolgani5 % 3 == 0) {
                five = a;
                three = danQolgani5 / 3;
                break;
            }
        }
        System.out.println(five + " " + three);


    }
}