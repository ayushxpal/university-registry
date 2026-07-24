import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class StackQueueDemo {
    public static void main(String[] args) {
        // ==========================================
        // SCENARIO A: STACK (LIFO)
        // ==========================================
        System.out.println("--- Scenario A: Stack (LIFO) ---");
        Stack<Integer> stack = new Stack<>();

        stack.push(10);      // Stack: [10]
        stack.push(20);      // Stack: [10, 20]
        
        int popped = stack.pop(); // Removes 20. Stack: [10]
        System.out.println("Popped value: " + popped);

        stack.push(30);      // Stack: [10, 30]

        System.out.println("Peek value: " + stack.peek()); // Looks at top (30)
        System.out.println("Remaining elements (bottom to top): " + stack);


        // ==========================================
        // SCENARIO B: QUEUE (FIFO)
        // ==========================================
        System.out.println("\n--- Scenario B: Queue (FIFO) ---");
        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);       // Queue (front to back): [10]
        queue.add(20);       // Queue (front to back): [10, 20]

        int dequeued = queue.poll(); // Removes front (10). Queue: [20]
        System.out.println("Dequeued value: " + dequeued);

        queue.add(30);       // Queue (front to back): [20, 30]

        System.out.println("Peek value: " + queue.peek()); // Looks at front (20)
        System.out.println("Remaining elements (front to back): " + queue);
    }
}
