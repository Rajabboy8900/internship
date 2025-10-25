import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class A272 {
    public static void main(String[] args) throws IOException {
        BufferedReader cin = new BufferedReader(new InputStreamReader(System.in));

        String line = cin.readLine();
        StringTokenizer str = new StringTokenizer(line);

        int maxEven = Integer.MIN_VALUE;
        int minOdd = Integer.MAX_VALUE;

        int index = 1;
        while (str.hasMoreTokens()) {
            int num = Integer.parseInt(str.nextToken());

            if (index % 2 == 0) {
                if (num > maxEven) {
                    maxEven = num;
                }
            } else {
                if (num < minOdd) {
                    minOdd = num;
                }
            }

            index++;
        }

        System.out.println(maxEven + minOdd);
    }
}
