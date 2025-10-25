import java.util.*;

public class A961 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int n = cin.nextInt();
        int m = cin.nextInt();
        cin.nextLine();

        char[][] a = new char[n][m];
        char[][] b = new char[n][m];

        for (int i = 0; i < n; i++) {
            String s = cin.nextLine();
            for (int j = 0; j < m; j++){
                a[i][j] = s.charAt(j);
            }
        }


        cin.nextLine();

        for (int i = 0; i < n; i++) {
            String s = cin.nextLine();
            for (int j = 0; j < m; j++){
                b[i][j] = s.charAt(j);
            }
        }

        int[] x1 = new int[128];
        int[] y1 = new int[128];
        int[] x2 = new int[128];
        int[] y2 = new int[128];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                char c = a[i][j];
                if (c != '.') {
                    x1[c] = i;
                    y1[c] = j;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                char c = b[i][j];
                if (c != '.') {
                    x2[c] = i;
                    y2[c] = j;
                }
            }
        }

        StringBuilder l = new StringBuilder();
        StringBuilder u = new StringBuilder();
        int cnt = 0;

        for (char c = 0; c < 128; c++) {
            if (x1[c] != 0 || y1[c] != 0 || x2[c] != 0 || y2[c] != 0) {
                if (x1[c] != x2[c] || y1[c] != y2[c]) {
                    cnt++;
                    if (Character.isLowerCase(c)) l.append(c);
                    else if (Character.isUpperCase(c)) u.append(c);
                }
            }
        }

        System.out.println(cnt);
        System.out.println(l.toString() + u.toString());
    }
}
