public class LoopsDemo {
    public static void main(String[] args) {
        // 1. Demonstration of a while loop
        System.out.println("--- While Loop Demonstration ---");
        int count = 1;
        while (count <= 3) {
            System.out.println("While count: " + count);
            count++;
        }

        // 2. Demonstration of a for loop (0-indexed, prints 3 times)
        System.out.println("\n--- For Loop Demonstration ---");
        for (int i = 0; i < 3; i++) {
            System.out.println("For index i: " + i);
        }
    }
}
