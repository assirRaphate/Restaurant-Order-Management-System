public class FullQueueException extends RuntimeException {
    public FullQueueException() {
        super("Queue is full! Cannot add more orders.");
    }
}