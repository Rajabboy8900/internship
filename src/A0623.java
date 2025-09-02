        import java.util.Scanner;

        public class A0623 {
            public static void main(String[] args) {
                Scanner cin = new Scanner(System.in);

                long n = cin.nextLong();

                int m = (int) (n % 60);
                int a1 = 1;
                int a2 = 1;

                int res;

                if (m == 0) {
                    res = 1;
                } else if (m == 1) {
                    res = 1;
                } else {
                    for (int i = 2; i <= m; i++) {
                        int d = (a1 + a2) % 10;
                        a1 = a2;
                        a2 = d;
                    }
                    res = a2;
                }
                System.out.println(res);

            }
        }
