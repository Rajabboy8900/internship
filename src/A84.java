import java.util.*;

public class A84 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        int m = cin.nextInt();
        cin.nextLine();

        char[][] arr = new char[n][m];
        int minRow = n, maxRow = -1, minCol = m, maxCol = -1;

        for (int i = 0; i < n; i++) {
            String line = cin.nextLine();
            for (int j = 0; j < m; j++) {
                arr[i][j] = line.charAt(j);
                if (arr[i][j] == '*') {
                    if (i < minRow) minRow = i;
                    if (i > maxRow) maxRow = i;
                    if (j < minCol) minCol = j;
                    if (j > maxCol) maxCol = j;
                }
            }
        }

        for (int i = minRow; i <= maxRow; i++) {
            for (int j = minCol; j <= maxCol; j++) {
                arr[i][j] = '*';
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.println(new String(arr[i]));
        }
    }
}