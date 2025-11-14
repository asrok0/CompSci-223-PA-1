import java.lang.Throwable;

public class Queue {

    private int maxQueueSize, front, rear, currentSize;
    private int[] queue;

    private IllegalArgumentException full = new IllegalArgumentException("Queue is full!");
    private IllegalArgumentException empty = new IllegalArgumentException("Queue is empty!");

    public Queue(int maxQueueSize) {
        if (maxQueueSize <= 0)
            System.out.println("Queue size should be a positive integer.");

        else {
            this.maxQueueSize = maxQueueSize;
            front = rear = 0;
            currentSize = 0;
            queue = new int[maxQueueSize];
        }
    } //End Queue

    public void enqueue(int val) throws Exception { //Complete this

        if (currentSize == maxQueueSize)
            throw full;

        queue[rear] = val;
        rear++;
        currentSize++;

        if (rear == maxQueueSize)
            rear = 0;

    } //End enqueue

    public int dequeue() throws Exception { //Complete this

        if (currentSize == 0)
            throw empty;

        int ret = queue[front];
        front++;
        currentSize--;

        if (front == maxQueueSize)
            front = 0;

        return ret;

    }   //End dequeue

    public int size() { //Complete this
        return currentSize;
    }   //End size

    public String toString() {
        if (size() == 0)
            return "[]";

        else {
            String output = "[";

            if (rear > front) {
                for (int i = front; i < rear-1; i++)
                    output += queue[i] + ", ";

                output += queue[rear-1] + "]";
            }

            else {
                for (int i = front; i < maxQueueSize-1; i++)
                    output += queue[i] + ", ";

                output += queue[maxQueueSize - 1];

                for (int i = 0; i < rear; i++)
                    output += ", " + queue[i];

                output += "]";
            }

            return output;

        }
    } //End toString
} //End Class
