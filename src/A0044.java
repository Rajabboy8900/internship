import java.util.Scanner;

public class A0044 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        String a = cin.nextLine();
        int count = 0;

        for (int i = 0; i < a.length() - 4; i++) {
            if (a.charAt(i) == '>' && a.charAt(i + 1) == '>' && a.charAt(i + 2) == '-' && a.charAt(i + 3) == '-' && a.charAt(i + 4) == '>') {
                count++;
            }
            if (a.charAt(i) == '<' && a.charAt(i + 1) == '-' && a.charAt(i + 2) == '-' && a.charAt(i + 3) == '<' && a.charAt(i + 4) == '<') {
                count++;
            }
        }
        System.out.println(count);
    }
}
