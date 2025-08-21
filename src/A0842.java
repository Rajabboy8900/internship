import java.util.Scanner;

public class A0842 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        long c = cin.nextLong();

        while (c % 2 == 0){
            c /= 2;
        }
        while (c % 5 == 0){
            c /= 5;
        }

        if (c == 1) {
            System.out.print("NO");
        }else {
            System.out.print("YES");
        }

    }
}
