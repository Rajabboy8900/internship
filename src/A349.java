import java.util.Scanner;

public class A349 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int m = cin.nextInt();
        int n = cin.nextInt();
        boolean[] prime = new boolean[n+1];
        for (int i = 0; i <= n; i++) {
            prime[i] = true;
        }
        for (int p = 2; p*p <= n; p++) {
            if (prime[p]) {
                for (int j = p*2; j <= n; j+=p) {
                    prime[j] = false;
                }
            }
        }
        boolean isPrime = true;
        for (int i = m; i <= n ; i++) {
            if (prime[i]) {
                isPrime = false;
                System.out.println(i);
            }
        } if (isPrime) System.out.println("Absent");
    }
}
