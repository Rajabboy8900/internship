    import java.util.Scanner;

    public class A0893 {
        public static void main(String[] args) {
            Scanner cin = new Scanner(System.in);

            long a = cin.nextLong();

            if (a == 1) {
                System.out.println(1);
            } else if (a == 2) {
                System.out.println(2);
            }else {

                long result =  a * (a - 1) * (a - 2);
                System.out.println(result);
            }

        }
    }