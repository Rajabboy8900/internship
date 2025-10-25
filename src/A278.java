import java.io.*;

public class A278 {
    public static void main(String[] args) throws IOException {
        BufferedReader cin = new BufferedReader(new InputStreamReader(System.in));
        String s = cin.readLine();
        String t = cin.readLine();
        int i = 0;
        for (int j = 0; j < t.length() && i < s.length(); j++) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
        }
        if (i == s.length())
            System.out.println("YES");
        else
            System.out.println("NO");
    }
}
