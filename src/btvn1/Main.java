package btvn1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserManager manager = new UserManager();

        int choice;

        do {

            System.out.println("\n========== MENU QUẢN LÝ NGƯỜI DÙNG ==========");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng");
            System.out.println("3. Hiển thị danh sách người dùng");
            System.out.println("4. Thoát");

            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();

                    System.out.print("Nhập email: ");
                    String email = sc.nextLine();

                    System.out.print("Nhập số điện thoại: ");
                    String phone = sc.nextLine();

                    Person p = new Person(name, email, phone);

                    manager.addUser(p);

                    break;

                case 2:

                    System.out.print("Nhập email cần xóa: ");
                    String removeEmail = sc.nextLine();

                    manager.removeUserByEmail(removeEmail);

                    break;

                case 3:

                    manager.displayUsers();

                    break;

                case 4:

                    System.out.println("Thoát chương trình.");

                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 4);

        sc.close();
    }
}
