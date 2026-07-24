public class VariablesDemo {
    public static void main(String[] args) {
        // 1. Declaring and initializing variables
        int age = 21;
        double cgpa = 6.47;
        boolean isBacklogCleared = true;
        char firstLetter = 'P';

        // 2. Printing them out using string concatenation (+)
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Backlog Cleared: " + isBacklogCleared);
        System.out.println("First Letter: " + firstLetter);
        
        // 3. Widening casting (automatic type promotion)
        // We can assign a whole number (int) to a decimal box (double) because no data is lost!
        cgpa = 7;
        System.out.println("Updated CGPA: " + cgpa);

        // 4. Narrowing casting (explicit casting)
        double price = 9.99;
        int truncatedPrice = (int) price;
        System.out.println("Truncated Price of 9.99 is: " + truncatedPrice);
    }
}
