public class Order {
    //Creating Order Data Feilds
    private int orderId;
    private String customerName;
    private String foodName;
    private double price;
    //Constructor 
    public Order(int orderId, String customerName, String foodName, double price) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.foodName = foodName;
        this.price = price;
    }
    //Getters
    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getFoodName() { return foodName; }
    public double getPrice() { return price; }
    // Prints all fields of the order
    public void DisplayOrder() {
        System.out.println("Order ID: " + orderId + " | Customer Name: " + customerName + " | Food Name: " + foodName + " | Price: $" + price);
    }
}