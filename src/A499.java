import java.util.Scanner;

public class A499 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int K = in.nextInt();
        int W = in.nextInt();

        int a1 = in.nextInt();
        int b1 = in.nextInt();
        int a2 = in.nextInt();
        int b2 = in.nextInt();
        int a3 = in.nextInt();
        int b3 = in.nextInt();


        boolean count = false;

        if (a1 <= W && b1 >= K)  count = true;
        if (a2 <= W && b2 >= K) count = true;
        if (a3 <= W && b3 >= K) count = true;

        if (a1 + a2 <= W && b1 + b2 >= K) count = true;
        if (a1 + a3 <= W && b1 + b3 >= K) count = true;
        if (a2 + a3 <= W && b2 + b3 >= K) count = true;

        if (a1 + a2 + a3 <= W && b1 + b2 + b3 >= K) count = true;

        System.out.println(count ?"YES":"NO");
    }
}

