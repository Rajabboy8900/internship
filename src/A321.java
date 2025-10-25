import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class A321 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        String str = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for (int i = 2; i < 37; i++) {
            int temp = n;
            String save = "";
            Set<Character> set = new HashSet<>();
            while (temp > 0) {
                char c = str.charAt(temp % i);
                temp /= i;
                save += c;
                set.add(c);
            }
            if (save.length() == set.size()) {
                System.out.print(i + " ");
            }
        }
    }
}