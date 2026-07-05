package practice;

import java.util.Scanner;

public class UserManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        String fullName = "";
        String email = "";
        String phone = "";
        String password = "";
        do {
            System.out.println("************ QUẢN LÝ NGƯỜI DÙNG *********");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hoá họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu họp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn cua bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Họ và tên: ");
                    fullName = scanner.nextLine();
                    System.out.print("Email: ");
                    email = scanner.nextLine();
                    System.out.print("Số điện thoại: ");
                    phone = scanner.nextLine();
                    System.out.print("Mật khẩu: ");
                    password = scanner.nextLine();
                    System.out.println("Đã lưu thông tin người dùng thành công");
                    break;
                case 2:
                    if (fullName.isEmpty()) {
                        System.out.println("Chưa có thông tin họ tên. Vui lòng chọn chức năng số 1");
                    } else {
                        fullName = fullName.trim();
                        String[] words = fullName.split(" ");
                        StringBuilder standardizedName = new StringBuilder();
                        for (String word : words) {
                            if (word.length() > 0) {
                                standardizedName.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1).toLowerCase()).append(" ");
                            }
                        }
                        fullName = standardizedName.toString().trim();
                        System.out.println("Họ tên sau khi chuẩn hoá: " + fullName);
                    }
                    break;
                case 3:
                    String emailRegex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";
                    if (email.matches(emailRegex)) {
                        System.out.println("Email '" + email + "' HỢP LỆ.");
                    } else {
                        System.out.println("Email '" + email + "' KHÔNG HỢP LỆ.");
                    }
                    break;
                case 4:
                    // Regex SĐT VN: Bắt đầu bằng 0, tiếp theo là 3, 5, 7, 8, 9 và 8 chữ số cuối
                    String phoneRegex = "^(0)(3|5|7|8|9)[0-9]{8}$";
                    if (phone.matches(phoneRegex)) {
                        System.out.println("Số điện thoại '" + phone + "' HỢP LỆ.");
                    } else {
                        System.out.println("Số điện thoại '" + phone + "' KHÔNG HỢP LỆ.");
                    }
                    break;
                case 5:
                    // Regex Mật khẩu: Ít nhất 8 ký tự, 1 chữ hoa, 1 chữ thường, 1 số, 1 ký tự đặc biệt
                    String passwordRegex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%!^&*]).{8,}$";
                    if (password.matches(passwordRegex)) {
                        System.out.println("Mật khẩu HỢP LỆ.");
                    } else {
                        System.out.println("Mật khẩu KHÔNG HỢP LỆ (Yêu cầu: >= 8 ký tự, chứa chữ hoa, thường, số, ký tự đặc biệt).");
                    }
                    break;
                case 6:
                    System.out.println("Đã thoát chương trình. Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, hãy nhập lại!");
                    break;
            }
        } while (choice != 6);

        scanner.close();
    }
}
