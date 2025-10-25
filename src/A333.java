import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class A333 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        String a = cin.next();
        String b = cin.next();
        String c = cin.next();

        boolean[] forA = new boolean[10];
        boolean[] forB = new boolean[10];
        boolean[] forC = new boolean[10];


        for (int i = 0; i < a.length(); i++) {
            int aa = a.charAt(i) - '0';
            forA[aa] = true;
        }

        for (int i = 0; i < b.length(); i++) {
            int bb = b.charAt(i) - '0';
            forB[bb] = true;
        }

        for (int i = 0; i < c.length(); i++) {
            int cc = c.charAt(i) - '0';
            forC[cc] = true;
        }

        List<Integer> common = new ArrayList<>();

        for (int i = 0; i <= 9 ; i++) {
            if (forA[i] && forB[i] && forC[i]) {
                common.add(i);

            }
        }
        System.out.println(common.size());
        for (int i = 0; i < common.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(common.get(i));
            }
        }

    }

