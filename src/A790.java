import java.util.*;

public class A790 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        int n = cin.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = cin.nextInt();
        }

        List<Integer> plus = new ArrayList<>();
        List<Integer> minus = new ArrayList<>();

        int plusSum = 0;
        int minusSum = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                plusSum += arr[i];
                plus.add(i + 1);
            } else if (arr[i] < 0) {
                minusSum += arr[i];
                minus.add(i + 1);
            }
        }

        int absPlus = Math.abs(plusSum);
        int absMinus = Math.abs(minusSum);

        if (absPlus > absMinus) {
            System.out.println(plus.size());
            for (int i = 0; i < plus.size(); i++) {
                System.out.print(plus.get(i));
                if (i < plus.size() - 1) System.out.print(" ");
            }
        } else if (absMinus > 0) {
            System.out.println(minus.size());
            for (int i = 0; i < minus.size(); i++) {
                System.out.print(minus.get(i));
                if (i < minus.size() - 1) System.out.print(" ");
            }
        } else {
            System.out.println(1);
            System.out.println(1);
        }
    }
}