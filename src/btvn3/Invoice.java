package btvn3;

public class Invoice {

    private int id;
    private String customerName;
    private double amount;

    public Invoice(int id, String customerName, double amount) {
        this.id = id;
        this.customerName = customerName;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getAmount() {
        return amount;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Tên hóa đơn: " + customerName +
                ", Số tiền: " + amount;
    }
}
