import java.util.*;

public class A0926 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        String[] grid = new String[n];
        int totalC = 0;
        int a = 1;
        int count = 0;

        for (int i = 0; i < n; i++) {
            grid[i] = cin.next();
            for (int j = 0; j < n; j++) {
                if (grid[i].charAt(j) == 'C') {
                    totalC++;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a+"");
                if (grid[i].charAt(j) == 'C') {
                    count++;
                    if (count == totalC / 2) {
                        a = 2;
                    }
                }
            }
            System.out.println();
        }
    }
}