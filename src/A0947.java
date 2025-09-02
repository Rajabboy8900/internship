import java.util.Scanner;

public class A0947 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        double X = Double.parseDouble(cin.nextLine());
        double sum = 0.0;
        int a = 0;

        while (sum < X){
            a++;
            sum += 1.0 / (a + 1);
        }
        System.out.println(a+ " card(s)");
    }
}































































//import java.io.*;
//
//public class Main {
//    public static void main(String[] args) throws Exception {
//        BufferedReader br = new BufferedReader(new FileReader("INPUT.TXT"));
//        PrintWriter out = new PrintWriter("OUTPUT.TXT");
//
//        double X = Double.parseDouble(br.readLine().trim()); // berilgan uzunlik
//        double sum = 0.0;
//        int n = 0;
//
//        // Sum >= X bo‘lguncha kartalarni qo‘shib boramiz
//        while (sum < X) {
//            n++;
//            sum += 1.0 / (n + 1); // har bir kartaning qo‘shilish qismini hisoblaymiz
//        }
//
//        out.println(n + " card(s)");
//
//        br.close();
//        out.close();
//    }
//}


















