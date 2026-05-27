package btvn4;

import java.util.ArrayList;

public class OrderManager implements Manage<Order> {
    private ArrayList<Order> orders = new ArrayList<>();

    @Override
    public void add(Order item) {

        orders.add(item);

        System.out.println("Đơn hàng đã được thêm thành công.");
    }

    @Override
    public void update(int index, Order item) {

        if (index >= 0 && index < orders.size()) {

            orders.set(index, item);

            System.out.println("Đơn hàng đã được sửa thành công.");

        } else {

            System.out.println("Vị trí không hợp lệ.");
        }
    }

    @Override
    public void delete(int index) {

        if (index >= 0 && index < orders.size()) {

            orders.remove(index);

            System.out.println("Đơn hàng đã được xóa.");

        } else {

            System.out.println("Vị trí không hợp lệ.");
        }
    }

    @Override
    public void display() {

        if (orders.isEmpty()) {

            System.out.println("Danh sách đơn hàng trống.");
            return;
        }

        System.out.println("===== DANH SÁCH ĐƠN HÀNG =====");

        for (int i = 0; i < orders.size(); i++) {

            System.out.println(i + ". " + orders.get(i));
        }
    }
}
