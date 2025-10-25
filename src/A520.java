import java.util.Scanner;

public class A520 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();

        int quti = n / 144;
        n = n % 144;

        int oram = n /12;
        int juft = n % 12;

        if (juft * 10.5 > 102.5) {
            oram++;
            juft = 0;
        }

        if (oram * 102.5 + juft * 10.5 > 1140) {
            quti++;
            oram = 0;
            juft = 0;
        }
        System.out.println(quti+" "+oram+" "+juft);
    }
}
