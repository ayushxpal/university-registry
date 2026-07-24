public class ArraysDemo {
    public static void main(String[] args) {
        // 1. Declare and initialize an array of 4 elements
        int[] numbers = {10, 20, 30, 40};

        // 2. Print the size of the array
        System.out.println("Array length: " + numbers.length);

        // 3. Access elements using indices
        System.out.println("First element (index 0): " + numbers[0]);
        System.out.println("Last element (index 3): " + numbers[3]);

        // 4. Try to access an invalid index (this will crash the program at runtime)
        System.out.println("Accessing index 4: ");
        System.out.println(numbers[4]); 
    }
}
