import java.util.Scanner;

public class A27 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int w = cin.nextInt();
        int h = cin.nextInt();
        int n = cin.nextInt();

        boolean[][] yes_no = new boolean[h][w];

        for (int i = 0; i < n; i++) {
            int x1 = cin.nextInt();
            int y1 = cin.nextInt();
            int x2 = cin.nextInt();
            int y2 = cin.nextInt();


            for (int j = y1; j < y2; j++) {
                for (int k = x1; k < x2; k++) {
                    yes_no[j][k] = true;
                }
            }
        }


        int count = 0;
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                if (!yes_no[i][j]){
                    count++;

                }
            }
        }
        System.out.println(count);
    }
}
