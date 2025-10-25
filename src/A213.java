import java.util.*;

public class A213 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int N = cin.nextInt();
        int[] points = new int[N];
        for (int i = 0; i < N; i++) {
            points[i] = cin.nextInt();
        }
        int bonus = cin.nextInt();
        int urinishlarSoni = cin.nextInt();
        int best =0;
        for (int i = 1; i <= urinishlarSoni; i++) {
            int total = 0;
            boolean yes_no = true;
            for (int j = 0; j < N; j++) {
                int result = cin.nextInt();
                if (result == 1) {
                    total += points[j];
                } else {
                    yes_no = false;
                }
            }
            if (yes_no) {
                total += bonus;
            }
            int penalty = 2 * (i - 1);
            int finalScore = total - penalty;
            if (finalScore > best) {
                best = finalScore;
            }
            System.out.println(best);
        }
    }
}