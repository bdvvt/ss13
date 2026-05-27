package btvn3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InvoiceManager manager = new InvoiceManager();

        int choice;

        do {

            System.out.println("\n=========== MENU QUẢN LÝ HÓA ĐƠN ===========");
            System.out.println("1. Thêm hóa đơn");
            System.out.println("2. Sửa hóa đơn");
            System.out.println("3. Xóa hóa đơn");
            System.out.println("4. Hiển thị danh sách hóa đơn");
            System.out.println("5. Thoát");

            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Nhập ID hóa đơn: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập tên khách hàng: ");
                    String name = sc.nextLine();

                    System.out.print("Nhập số tiền: ");
                    double amount = Double.parseDouble(sc.nextLine());

                    Invoice invoice = new Invoice(id, name, amount);

                    manager.add(invoice);

                    break;

                case 2:

                    manager.display();

                    System.out.print("Nhập vị trí cần sửa: ");
                    int updateIndex = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập ID mới: ");
                    int newId = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập tên khách hàng mới: ");
                    String newName = sc.nextLine();

                    System.out.print("Nhập số tiền mới: ");
                    double newAmount = Double.parseDouble(sc.nextLine());

                    Invoice newInvoice =
                            new Invoice(newId, newName, newAmount);

                    manager.update(updateIndex, newInvoice);

                    break;

                case 3:

                    manager.display();

                    System.out.print("Nhập vị trí cần xóa: ");
                    int deleteIndex = Integer.parseInt(sc.nextLine());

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
