import java.util.HashMap;

public class FrequencyMapDemo {
    public static void main(String[] args) {
        String[] items = {"apple", "banana", "apple", "cherry", "banana", "apple"};
        HashMap<String, Integer> countMap = new HashMap<>();

        // Loop through each item in the array
        for (String item : items) {
            // Check if the item is NOT in our map yet
            if (!countMap.containsKey(item)) {
                // Since we are looking at it, we have seen it exactly 1 time.
                // Initialize it in the map with a count of 1.
                countMap.put(item, 1);
            } else {
                // If it IS already in the map, we fetch the old count, add 1 to it,
                // and put it back (which overwrites the old count).
                int oldCount = countMap.get(item);
                countMap.put(item, oldCount + 1);
            }
        }

        System.out.println("--- Frequency Map Result ---");
        System.out.println(countMap);
    }
}
