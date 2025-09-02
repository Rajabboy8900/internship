import java.util.Scanner;

public class A0079 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int A = cin.nextInt();
        int B = cin.nextInt();

        int oxrgi = A % 10;

        int[][] m = {
                {0},
                {1},
                {2, 4, 8, 6},
                {3, 9, 7, 1},
                {4, 6},
                {5},
                {6},
                {7, 9, 3, 1},
                {8, 4, 2, 6},
                {9, 1}
        };
        int[] c = m[oxrgi];
        int len = c.length;

        int E = B % len;
        if (E == 0){
            E = len;

        }
        System.out.println(c[E -1]);
    }
}


