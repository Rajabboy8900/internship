import java.util.Scanner;

public class A0511 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int c = cin.nextInt();
        int maxPeople = 145;


        if (c > maxPeople) {
            System.out.println("NO");
            return;
        }

        int minutes;

        if (c % 2 == 1) {
            int a = (c + 1) / 2;
            minutes = (a - 1) * 10;
        } else {

            int a = c / 2;
            minutes = 5 + (a - 1) * 10;
        }
        int hours = minutes / 60;
        int mins = minutes % 60;

        System.out.println(hours + " " + mins);
    }
}