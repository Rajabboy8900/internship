import java.util.Scanner;

public class A164 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String chipta  = cin.next();


        int len = chipta.length();

        boolean omadli_chipta = false;

        for (int i = 1; i < len; i++) {
            String chap = chipta.substring(0, i);
            String right = chipta.substring(i);

            String s1 = chap;
            while (s1.length()> 1){
                int sum = 0;
                for (int j = 0; j < s1.length(); j++) {
                    sum += s1.charAt(j) - '0';
                }
                    s1 = Integer.toString(sum);
            }

            String s2 = right;
            while (s2.length() > 1){
                int sum = 0;
                for (int j = 0; j < s2.length(); j++) {
                    sum += s2.charAt(j) - '0';
                }
                s2 = Integer.toString(sum);
            }

            if (s1.equals(s2)) {
                omadli_chipta = true;
            }
        }

        if (omadli_chipta) {
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}
