import java.util.Scanner;

public class A576 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int a = cin.nextInt();
        if (a == 1) {
            System.out.println(0);
            return;
        }
        int count = 0;

        for (int i = 1; i <= a; i++) {
            int j;
            int limit = (int) Math.sqrt(Math.min(i, a));
            for (j = 2; j <= limit; j++) {

                if (i % j == 0) {
                    int other = i / j;
                    if (a % j == 0 || a % other == 0) {
                        break;
                    }
                }
            }

            if (j > limit) {
                if (i != 1 && a % i == 0 )continue; {
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}

//
//import java.util.Scanner;  // Scanner sinfini import qilamiz, foydalanuvchidan input olish uchun
//
//public class A576 {
//    public static void main(String[] args) {
//        Scanner cin = new Scanner(System.in); // Scanner obyektini yaratamiz
//        int a = cin.nextInt();                 // Foydalanuvchidan butun son (N) olamiz
//        if (a == 1) {                          // Agar son 1 bo'lsa
//            System.out.println(0);             // N bilan nisbatan tub sonlar yo'q
//            return;                             // Dasturdan chiqamiz
//        }
//        int count = 0;                          // N bilan nisbatan tub sonlar sonini saqlash uchun o'zgaruvchi
//
//        // 1 dan a gacha bo'lgan barcha sonlarni tekshiramiz
//        for (int i = 1; i <= a; i++) {
//            int j;
//            int limit = (int) Math.sqrt(Math.min(i, a));  // i va a dan kichik sonlarni tekshirishni tezlashtirish uchun limit
//
//            // i sonining tub bo'luvchilarini tekshiramiz
//            for (j = 2; j <= limit; j++) {
//                if (i % j == 0) {             // Agar i j ga bo'linsa
//                    int other = i / j;        // i ni j ga bo'lgandagi boshqa bo'luvchini olamiz
//                    if (a % j == 0 || a % other == 0) { // Agar a ham j yoki other ga bo'linsa
//                        break;                // i va a umumiy bo'luvchi bor, demak nisbatan tub emas
//                    }
//                }
//            }
//
//            // Agar ichki sikl tugagan bo'lsa va umumiy bo'luvchi topilmagan bo'lsa
//            if (j > limit) {
//                if (i != 1 && a % i == 0) continue; // Agar i a ga bo'linsa va i=1 emas, hisoblamaymiz
//                {
//                    count++;                        // N bilan nisbatan tub son topildi, sanaymiz
//                }
//            }
//        }
//        System.out.println(count);  // Natijani chi
