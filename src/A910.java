import java.util.*;
public class A910 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        int m = cin.nextInt();

        long sum = 0;
        long factorial = 1;
        long daraja = 1;

        for (int i = 1; i <= n; i++) {

            factorial = (factorial * i) % m;
            daraja = (daraja * 2) % m;
            long temp = (factorial * daraja) % m;
            sum = (sum + temp) % m;

            if (factorial == 0) break;
        }
        System.out.println(sum);
    }
}
