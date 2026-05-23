package exercise04;

import java.util.Scanner;
import java.util.Random;

public class RandomStringGenerator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Nhập độ dài chuỗi (n): ");
        int n = sc.nextInt();

        if (n < 1 || n > 1000) {
            System.out.println("n phải nằm trong khoảng 1 đến 1000");
            sc.close();
            return;
        }

        String result = generateRandomString(n, rand);
        System.out.println(result);

        sc.close();
    }

    private static String generateRandomString(int n, Random rand) {
        StringBuilder sb = new StringBuilder(n);

        for (int i = 0; i < n; i++) {
            int type = rand.nextInt(3);

            switch (type) {
                case 0:
                    sb.append((char) (rand.nextInt(26) + 'A'));
                    break;
                case 1:
                    sb.append((char) (rand.nextInt(26) + 'a'));
                    break;
                case 2:
                    sb.append((char) (rand.nextInt(10) + '0'));
                    break;
            }
        }

        return sb.toString();
    }
}
