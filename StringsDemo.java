public class StringsDemo {
    public static void main(String[] args) {
        // 1. String creation
        String a = "Java";
        String b = "Java";
        String c = new String("Java");

        // 2. Comparisons
        System.out.println("--- String Comparison ---");
        System.out.println("a == b (Same pool literal?): " + (a == b)); // true
        System.out.println("a == c (Same heap address?): " + (a == c)); // false (new keyword)
        System.out.println("a.equals(c) (Same text content?): " + a.equals(c)); // true

        // 3. String Methods (Common tools)
        System.out.println("\n--- String Methods ---");
        System.out.println("Length of 'Java': " + a.length());
        System.out.println("Uppercase: " + a.toUpperCase());
        System.out.println("Character at index 0: " + a.charAt(0));
        System.out.println("Substring (0 to 2): " + a.substring(0, 2)); // prints "Ja"

        // 4. Immutability Proof
        System.out.println("\n--- Immutability Proof ---");
        String s = "Hello";
        s.toUpperCase(); // We call the method, but don't assign it anywhere!
        System.out.println("Value of s: " + s); 
    }
}
