package btvn4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OrderManager manager = new OrderManager();

        int choice;

        do {

            System.out.println("\n========== MENU QUẢN LÝ ĐƠN HÀNG ==========");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");

            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Nhập mã đơn hàng: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập tên khách hàng: ");
                    String customer = sc.nextLine();

                    System.out.print("Nhập tổng tiền: ");
                    double total = Double.parseDouble(sc.nextLine());

                    Order order = new Order(id, customer, total);

                    manager.add(order);

                    break;

                case 2:

                    manager.display();

                    System.out.print("Nhập vị trí cần sửa: ");
                    int updateIndex =
                            Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập mã mới: ");
                    int newId =
                            Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập tên khách hàng mới: ");
                    String newCustomer = sc.nextLine();

                    System.out.print("Nhập tổng tiền mới: ");
                    double newTotal =
                            Double.parseDouble(sc.nextLine());

                    Order newOrder =
                            new Order(newId, newCustomer, newTotal);

                    manager.update(updateIndex, newOrder);

                    break;

                case 3:

                    manager.display();

                    System.out.print("Nhập vị trí cần xóa: ");

                    int deleteIndex =
                            Integer.parseInt(sc.nextLine());

                    manager.delete(deleteIndex);

                    break;

                case 4:

                    manager.display();

                    break;

                case 5:

                    System.out.println("Thoát chương trình.");

                    break;

                default:

                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 5);

        sc.close();
    }
}
