public class ArraysPassDemo {
    public static void main(String[] args) {
        int[] scores = {45, 80, 55, 90, 75};
        int passCount = 0;

        // Loop through each score in the scores array
        for (int score : scores) {
            // Check if the score is 50 or above (based on our problem specification)
            if (score >= 50) {
                passCount++; // Increment the counter
            }
        }

        System.out.println("Total students: " + scores.length);
        System.out.println("Passing students (score >= 50): " + passCount);
    }
}
