//import java.io.*;
//
//public class Main {
//    public static void main(String[] args) throws Exception {
//        BufferedReader reader = new BufferedReader(new FileReader("INPUT.TXT"));
//        String chipta = reader.readLine().trim();
//        reader.close();
//
//        int n = chipta.length();
//        boolean omadli = false;
//
//        for (int i = 1; i < n; i++) {
//            String chap = chipta.substring(0, i);
//            String ong = chipta.substring(i);
//
//            String s1 = chap;
//            while (s1.length() > 1) {
//                int yigindi = 0;
//                for (int j = 0; j < s1.length(); j++) {
//                    yigindi += s1.charAt(j) - '0';
//                }
//                s1 = Integer.toString(yigindi);
//            }
//
//            String s2 = ong;
//            while (s2.length() > 1) {
//                int yigindi    = 0;
//                for (int j = 0; j < s2.length(); j++) {
//                    yigindi += s2.charAt(j) - '0';
//                }
//                s2 = Integer.toString(yigindi);
//            }
//
//            if (s1.equals(s2)) {
//                omadli = true;
//                break;
//            }
//        }
//
//        if (omadli) {
//            writer.write("HA");
//        } else {
//            writer.write("YO‘Q");
//        }
//        writer.close();
//    }
//}
