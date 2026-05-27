package btvn4;

public class Order {
    private int id;
    private String customer;
    private double total;

    public Order(int id, String customer, double total) {
        this.id = id;
        this.customer = customer;
        this.total = total;
    }

    public int getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public double getTotal() {
        return total;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Mã đơn hàng: " + id
                + ", Tên khách hàng: " + customer
                + ", Tổng tiền: " + total;
    }
}
