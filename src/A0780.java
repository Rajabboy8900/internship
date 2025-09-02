import java.util.Scanner;

public class A0780 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int V = cin.nextInt();
        int sum = 0;
        int n = 0;

        while (sum < V){
            n++;
            sum += n;
        }
        System.out.println(n);


    }
}
