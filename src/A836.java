import java.util.*;

public class A836 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        long n = cin.nextLong();
        int[] m = new int[Math.toIntExact(n)];

        for (int i = 0; i < n; i++) {
            m[i] = cin.nextInt();
        }
        List<Integer> list = new ArrayList<>();

        for (int num : m) {
            if (num % 2 == 0) {
                int digit = (num / 64) % 8;
                if (digit % 2  == 1) {
                    list.add(num);
                }
            }
        }

        Collections.sort(list);

        System.out.println(list.size());
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i)+" ");
        }
    }
}
