import java.util.ArrayList;

public class GraphDemo {
    public static void main(String[] args) {
        int vertices = 4; // 0: Alex, 1: Priya, 2: Bob, 3: Amit

        // ==========================================
        // SCENARIO A: UNDIRECTED GRAPH (Facebook)
        // ==========================================
        System.out.println("--- Scenario A: Undirected Graph (Adjacency List) ---");
        
        // Create an array of ArrayLists
        ArrayList<Integer>[] undirectedGraph = new ArrayList[vertices];
        for (int i = 0; i < vertices; i++) {
            undirectedGraph[i] = new ArrayList<>();
        }

        // Add friendships (two-way edges)
        // Alex (0) <-> Priya (1)
        undirectedGraph[0].add(1);
        undirectedGraph[1].add(0);

        // Alex (0) <-> Bob (2)
        undirectedGraph[0].add(2);
        undirectedGraph[2].add(0);

        // Priya (1) <-> Amit (3)
        undirectedGraph[1].add(3);
        undirectedGraph[3].add(1);

        // Print Adjacency Lists
        for (int i = 0; i < vertices; i++) {
            System.out.println("Node " + i + "'s Friend List: " + undirectedGraph[i]);
        }


        // ==========================================
        // SCENARIO B: DIRECTED GRAPH (Instagram)
        // ==========================================
        System.out.println("\n--- Scenario B: Directed Graph (Following List) ---");
        
        ArrayList<Integer>[] directedGraph = new ArrayList[vertices];
        for (int i = 0; i < vertices; i++) {
            directedGraph[i] = new ArrayList<>();
        }

        // Add following connections (one-way edges)
        // Alex (0) follows Priya (1)
        directedGraph[0].add(1);

        // Priya (1) follows Amit (3)
        directedGraph[1].add(3);

        // Bob (2) follows Alex (0)
        directedGraph[2].add(0);

        // Print Adjacency Lists
        for (int i = 0; i < vertices; i++) {
            System.out.println("Node " + i + " follows: " + directedGraph[i]);
        }
    }
}
