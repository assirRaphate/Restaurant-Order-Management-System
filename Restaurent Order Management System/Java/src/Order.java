public class Order {
    private int orderId;
    private String customerName;
    private String foodName;
    private double price;

    public Order(int orderId, String customerName, String foodName, double price) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.foodName = foodName;
        this.price = price;
    }

    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getFoodName() { return foodName; }
    public double getPrice() { return price; }

    public void DisplayOrder() {
        System.out.println("Order ID: " + orderId + " | Customer Name: " + customerName + " | Food Name: " + foodName + " | Price: $" + price);
    }
}