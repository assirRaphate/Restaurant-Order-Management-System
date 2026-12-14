public class Demo {
    public static void main() {
        // Create a circular queue that stores Order objects
        CircularArrayQueue<Order> orderQueue = new CircularArrayQueue<>();

        // Adding sample orders
        orderQueue.enqueue(new Order(101, "Ahmed", "Rice", 5.0));
        orderQueue.enqueue(new Order(102, "Amina", "Pizza", 8.0));
        orderQueue.enqueue(new Order(103, "Ali", "Pasta", 6.0));
        orderQueue.enqueue(new Order(104, "Fatima", "Burger", 7.5));

        //print all orders
        System.out.println("All Pending Orders:");
        orderQueue.printQueue();

        //first and last orders
        System.out.println("First Order:");
        orderQueue.first().DisplayOrder();
        System.out.println("Last Order:");
        orderQueue.last().DisplayOrder();

        System.out.println("Total Pending Orders: " + orderQueue.size());
        //(remove) the first order
        System.out.println("Processing First Order:");
        orderQueue.dequeue().DisplayOrder();

        // Print remaining orders in the queue
        System.out.println("Remaining Orders: " + orderQueue.size());

        System.out.println("Updated Queue:");
        orderQueue.printQueue();
    }
}