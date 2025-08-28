public class Order {
    private int orderId;
    private String customerName;
    private String shippingAddress;  // NEW
    private Book book;               // single book (you could later expand to a list)
    private int quantity;            // how many copies

    public Order(int orderId, String customerName, String shippingAddress, Book book, int quantity) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.shippingAddress = shippingAddress;
        this.book = book;
        this.quantity = quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public Book getBook() {
        return book;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", customerName='" + customerName + '\'' +
                ", shippingAddress='" + shippingAddress + '\'' +
                ", book=" + book.getBookName() +
                ", quantity=" + quantity +
                '}';
    }
}
