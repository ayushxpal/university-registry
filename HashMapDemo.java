import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {
        // 1. Create a HashMap: Key is String (Name), Value is Double (CGPA)
        HashMap<String, Double> studentMap = new HashMap<>();

        // 2. Insert Key-Value pairs using put()
        studentMap.put("Alex", 6.47);
        studentMap.put("Priya", 8.5);
        studentMap.put("Bob", 9.1);

        System.out.println("--- Original HashMap ---");
        System.out.println(studentMap);

        // 3. Overwriting a value (Keys must be unique!)
        // Putting "Alex" again will overwrite the old value (6.47) with the new one (7.8)
        System.out.println("\n--- Updating Alex's CGPA ---");
        studentMap.put("Alex", 7.8); 
        System.out.println(studentMap);

        // 4. Constant-Time Lookup O(1) using get()
        System.out.println("\n--- Fast O(1) Lookup ---");
        String searchKey = "Priya";
        if (studentMap.containsKey(searchKey)) {
            double cgpa = studentMap.get(searchKey); // Jumps directly to Priya's locker!
            System.out.println(searchKey + "'s CGPA: " + cgpa);
        } else {
            System.out.println(searchKey + " not found.");
        }

        // 5. Deleting an entry
        System.out.println("\n--- Deleting Bob ---");
        studentMap.remove("Bob");
        System.out.println(studentMap);
    }
}
