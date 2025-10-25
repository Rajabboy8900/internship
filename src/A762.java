import java.util.Scanner;
public class A762 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        int k = 0;
        while (n > 3){
            k = k + 1;
            n = (n +2)/ 3;
        }
        System.out.println(k + 1);
    }
}