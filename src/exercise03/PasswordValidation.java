package exercise03;

import java.util.Scanner;

public class PasswordValidation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập mật khẩu: ");
        String password = sc.nextLine();

        if (isValidPassword(password)) {
            System.out.println("Mật khẩu hợp lệ");
        } else {
            System.out.println("Mật khẩu không hợp lệ");
        }

        sc.close();
    }

    private static boolean isValidPassword(String password) {
        String regex = "^(?=.*[A-Z])"
                + "(?=.*[a-z])"
                + "(?=.*\\d)"
                + "(?=.*[!@#$%^&*()_+=\\-\\[\\]{};':\"\\\\|,.<>\\/?])"
                + ".{8,}$";

        return password.matches(regex);
    }
}