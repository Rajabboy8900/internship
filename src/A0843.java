import java.util.Scanner;

public class A0843 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        long N = cin.nextLong();
        long M = cin.nextLong();
        long F = cin.nextLong();
        long L = cin.nextLong();

       long hechBolmaganda = N - L;
       long harIkkala = M + F - hechBolmaganda;
       long onlyM = M - harIkkala;
       long onlyF = F - harIkkala;

        System.out.println(harIkkala+" "+onlyM+" "+onlyF);
    }
}
