// A class showing Method Overloading (Compile-time Polymorphism)
class Calculator {
    // 1. Add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // 2. Add three integers (Overloaded by count of parameters)
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // 3. Add two doubles (Overloaded by type of parameters)
    public double add(double a, double b) {
        return a + b;
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        // --- PART 1: Method Overloading (Compile-Time) ---
        System.out.println("--- Compile-Time Polymorphism (Overloading) ---");
        Calculator calc = new Calculator();

        // The compiler looks at the arguments and links to the correct method instantly:
        System.out.println("Add 2 ints: " + calc.add(5, 10));          // Links to add(int, int)
        System.out.println("Add 3 ints: " + calc.add(5, 10, 15));      // Links to add(int, int, int)
        System.out.println("Add 2 doubles: " + calc.add(5.5, 10.5));   // Links to add(double, double)


        // --- PART 2: Method Overriding (Run-Time) ---
        System.out.println("\n--- Run-Time Polymorphism (Overriding) ---");

        // Reference is Person (Stack), but actual object is Student (Heap)
        Person p = new Student("Bob", "bob@university.com", 8.0);

        // At compile-time, the compiler checks if Person has displayInfo(). (Yes)
        // At runtime, the JVM looks at the heap object (Student) and runs Student's overridden displayInfo().
        p.displayInfo();
    }
}
