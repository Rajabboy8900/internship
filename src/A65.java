import java.util.*;

public class A65 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        String s = cin.nextLine();

        int n = cin.nextInt();
        cin.nextLine();

        String[] srr = new String[n];
        for (int i = 0; i < n; i++) {
            srr[i] = cin.nextLine();
        }

        int min = Integer.MAX_VALUE;
        int[] dist = new int[n];

        for (int i = 0; i < n; i++) {
            int cnt = 0;
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) != srr[i].charAt(j)){
                    cnt++;
                }
            }
            dist[i] = cnt;
            if (cnt < min){
                min = cnt;
            }
        }

        int count = 0;
        for (int i = 0; i < n; i++) {
            if (dist[i] == min){
                count++;
            }
        }

        System.out.println(count);

        for (int i = 0; i < n; i++) {
            if (dist[i] == min) {
                System.out.print(i + 1 + " ");
            }
        }
    }
}