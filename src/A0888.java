import java.util.Scanner;

public class A0888 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int N = cin.nextInt();
        int[] answers = new int[N];

        for (int i = 0; i < N; i++) {
            answers[i] = cin.nextInt();
        }

        long score = 0;
        long count = 3;

        for (int i = 0; i < N; i++) {
            if (answers[i] == 1) {
                score += count;
                count++;
            } else {
                count = Math.max(3, count - 3);
            }
        }
        System.out.println(score);
    }
}
