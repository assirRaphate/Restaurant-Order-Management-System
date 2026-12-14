public class CircularArrayQueue<T> {
    // Generic circular array queue
    private final static int DEFAULT_CAPACITY = 5;
    private int front, rear, count;
    private T[] queue;

    // Default constructor
    public CircularArrayQueue() {
        this(DEFAULT_CAPACITY);
    }
    // Constructor with custom
    public CircularArrayQueue(int initialCapacity) {
        front = rear = count = 0;
        queue = (T[]) (new Object[initialCapacity]);
    }


    // Adding a new element at the rear of the queue
    public void enqueue(T element) {
        if (size() == queue.length) {
            expandCapacity();
        }
        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        count++;
    }

    // Removing and returns the oldest element from the front
    public T dequeue() throws EmptyQueueException {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        T result = queue[front];
        queue[front] = null;
        front = (front + 1) % queue.length;
        count--;
        return result;
    }

    // Returns the front element without removing it
    public T first() throws EmptyQueueException {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        return queue[front];
    }
    // Returns the recently added element
    public T last() throws EmptyQueueException {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        int lastIndex = (rear - 1 + queue.length) % queue.length;
        return queue[lastIndex];
    }
    //Return The size Of the Queue
    public int size() {
        return count;
    }
    //Checks Queue Is Empty
    public boolean isEmpty() {
        return count == 0;
    }

    // Displays every  order from front to rear
    public void printQueue() throws EmptyQueueException {
        if (isEmpty()) {
            throw new EmptyQueueException();
        }
        int index = front;
        for (int i = 0; i < count; i++) {
            ((Order) queue[index]).DisplayOrder();
            index = (index + 1) % queue.length;
        }
    }

    //clearing
    public void clear() {
        queue = (T[]) (new Object[DEFAULT_CAPACITY]);
        front = rear = count = 0;
    }
    //Expand the Capacity
    private void expandCapacity() {
        T[] larger = (T[]) (new Object[queue.length * 2]);
        for (int scan = 0; scan < count; scan++) {
            larger[scan] = queue[front];
            front = (front + 1) % queue.length;
        }
        front = 0;
        rear = count;
        queue = larger;
    }
}
