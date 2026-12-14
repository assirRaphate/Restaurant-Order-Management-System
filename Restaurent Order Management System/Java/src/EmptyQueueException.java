public class EmptyQueueException extends RuntimeException {
    public EmptyQueueException() {
        super("Queue is empty! No orders available.");
    }
}