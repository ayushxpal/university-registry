class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    public TreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

class BinarySearchTree {
    TreeNode root;

    // Helper method to insert a value recursively
    public void insert(int val) {
        root = insertRec(root, val);
    }

    private TreeNode insertRec(TreeNode root, int val) {
        // If the tree/subtree is empty, create and return a new node
        if (root == null) {
            return new TreeNode(val);
        }

        // Otherwise, traverse down the tree
        if (val < root.val) {
            root.left = insertRec(root.left, val);  // Go left if smaller
        } else if (val > root.val) {
            root.right = insertRec(root.right, val); // Go right if larger
        }

        return root;
    }

    // Inorder Traversal: Left -> Root -> Right
    // (This prints the BST elements in sorted ascending order!)
    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(TreeNode root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.val + " ");
            inorderRec(root.right);
        }
    }
}

public class BSTDemo {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        // 1. Insert elements in order: 50, 30, 70, 20, 40
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);

        System.out.println("--- BST Inorder Traversal ---");
        System.out.print("Sorted Elements: ");
        bst.inorder(); // Should print: 20 30 40 50 70

        // 2. Insert 60
        System.out.println("\n--- Inserting 60 ---");
        bst.insert(60);
        System.out.print("Sorted Elements after inserting 60: ");
        bst.inorder(); // Should print: 20 30 40 50 60 70
    }
}
