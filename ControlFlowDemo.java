public class ControlFlowDemo {
    public static void main(String[] args) {
        // Scenario 1: Roller Coaster Boarding (Logical &&)
        int age = 13;
        int height = 115; // in cm

        System.out.println("--- Roller Coaster Check ---");
        if (age >= 12 && height >= 120) {
            System.out.println("Allowed to board!");
        } else {
            System.out.println("Access denied: You must be at least 12 years old AND 120 cm tall.");
        }

        // Scenario 2: Student Grading (Else-If Chain)
        int score = 85;

        System.out.println("\n--- Grading Check ---");
        if (score >= 90) {
            System.out.println("Grade A");
        } else if (score >= 80) {
            System.out.println("Grade B");
        } else if (score >= 70) {
            System.out.println("Grade C");
        } else {
            System.out.println("Grade F");
        }
    }
}
