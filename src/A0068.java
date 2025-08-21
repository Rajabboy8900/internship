import java.util.Scanner;

public class A0068 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String start = cin.nextLine();

        int X = cin.nextInt();

        if (start.equals("Home")) {
            if (X == 1 || X % 2== 0) {
                System.out.println("Yes");
            } else {
                System.out.println("Yes");
            }
        }else {
            if ( X % 2 == 1) {
                System.out.println("Yes");
            }else{
                System.out.println("No");
            }
        }
    }
}

