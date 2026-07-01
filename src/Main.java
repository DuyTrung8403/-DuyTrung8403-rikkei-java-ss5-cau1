import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập email của bạn: ");
        String email = sc.nextLine();
        String msg = isEmail(email) ?"Email hợp lệ" : "Email không hợp lệ";
        System.out.println(msg);
    }

    public static boolean isEmail(String email) {
        email = email.trim();
        final String regex= "^[\\w.]+@\\w+\\.\\w+$";
        return email.matches(regex);
    }
}