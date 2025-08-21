import java.util.Scanner;

public class A0924 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String[] b = new  String[4];
        for (int i = 0; i < 4; i++) {
            b[i] = cin.next();
        }


        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                char a = b[i].charAt(j);
                if( b[i].charAt(j + 1) == a &&
                    b[i + 1].charAt(j) == a &&
                    b[i + 1].charAt(j + 1) == a){
                    System.out.println("No");
                    return;
                }
            }
        }
        System.out.println("Yes");
    }
}
