class BinarySearchTree {
    private TreeNode root;
    public BinarySearchTree() {
        this.root = null;
    }
    // Insertion in BST
    public void insert(int val) {
        root = insertRec(root, val);
    }
    private TreeNode insertRec(TreeNode root, int val) {
        if (root == null) {
            root = new TreeNode(val);
            return root;
        }
        if (val < root.val) {
            root.left = insertRec(root.left, val);
        } else if (val > root.val) {
            root.right = insertRec(root.right, val);
        }
        return root;
    }
    // Searching in BST
    public boolean search(int val) {
        return searchRec(root, val);
    }
    private boolean searchRec(TreeNode root, int val) {
        if (root == null || root.val == val) {
            return root != null;
        }
        if (val < root.val) {
            return searchRec(root.left, val);
        } else {
            return searchRec(root.right, val);
        }
    }
    // Deletion in BST
    public void delete(int val) {
        root = deleteRec(root, val);
    }
    private TreeNode deleteRec(TreeNode root, int val) {
        if (root == null) {
            return null;
        }
        if (val < root.val) {
            root.left = deleteRec(root.left, val);
        } else if (val > root.val) {
            root.right = deleteRec(root.right, val);
        } else {
            // Node with only one child or no child
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }
            // Node with two children
            root.val = minValue(root.right);
            // Delete the inorder successor
            root.right = deleteRec(root.right, root.val);
        }
        return root;
    }
    private int minValue(TreeNode root) {
        int minValue = root.val;
        while (root.left != null) {
            minValue = root.left.val;
            root = root.left;
        }
        return minValue;
    }
}