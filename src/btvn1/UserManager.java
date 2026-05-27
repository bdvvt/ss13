package btvn1;

import java.util.LinkedList;

public class UserManager {
    private LinkedList<Person> users = new LinkedList<>();
    public void addUser(Person p) {
        users.add(p);
        System.out.println("Người dùng đã được thêm thành công.");
    }
    public void removeUserByEmail(String email) {
        for (Person p : users) {
            if (p.getEmail().equalsIgnoreCase(email)){
                users.remove(p);
                System.out.println("Người dùng đã được xóa.");
                return;
            }
        }
        System.out.println("Không tìm thấy người dùng.");
    }
    public  void displayUsers(){for (Person p : users) {
        System.out.println(p);
    }
        if (users.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }
        System.out.println("===== DANH SÁCH NGƯỜI DÙNG =====");

        for (Person p : users) {
            System.out.println(p);
        }
    }

}
