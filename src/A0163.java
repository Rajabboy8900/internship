import java.util.Scanner;

public class A0163 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String a = cin.nextLine();

        char amal = a.charAt(1);

        char birinchi = a.charAt(0);
        char ikkinchi = a.charAt(2);
        char uchinchi = a.charAt(4);

        int x = 0;

        if (birinchi == 'x') {
            int b = ikkinchi - '0';
            int c = uchinchi - '0';
            if (amal == '+') {
                x = c - b;
            } else {
                x = c + b;
            }
        } else if (ikkinchi == 'x') {
            int a1 = birinchi - '0';
            int c = uchinchi - '0';
            if (amal == '+') {
                x = c - a1;
            } else {
                x = a1 - c;
            }
        } else {
            int a1 = birinchi - '0';
            int b = ikkinchi - '0';
            if (amal == '+') {
                x = a1 + b;
            } else {
                x = a1 - b;
            }
        }

        System.out.println(x);
    }
}
