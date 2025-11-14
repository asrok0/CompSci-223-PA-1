import java.lang.Throwable;

public class Stack {

    private int maxStackSize, topOfStack;
    private int[] stack;

    private IllegalArgumentException full = new IllegalArgumentException("Stack is full!");
    private IllegalArgumentException empty = new IllegalArgumentException("Stack is empty!");

    public Stack(int maxStackSize) {
        if (maxStackSize <= 0)
            System.out.println("Stack size should be a positive integer.");

        else {
            this.maxStackSize = maxStackSize;
            topOfStack = -1;
            stack = new int[maxStackSize];
        }
    } //End Stack

    public void push(int val) throws Exception { //complete this

        if (topOfStack == maxStackSize-1)
            throw full;

        topOfStack++;
        stack[topOfStack] = val;

    } //End push

    public int pop() throws Exception { //complete this

        if (topOfStack == -1)
            throw empty;

        int popped = stack[topOfStack];
        topOfStack--;

        return popped;

    } //End pop

    public int size() { //complete this
        return topOfStack+1;
    } //End size

    public String toString() {
        if (size() == 0)
            return "[]";

        String out = "[";

        for (int i = 0; i < topOfStack; i++) {
            out += stack[i] + ", ";
        }

        out += stack[topOfStack] + "]";

        return out;
    } //End toString
} //End Class
