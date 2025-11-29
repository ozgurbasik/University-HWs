class AVLTree {
    private AVLNode root;

    public AVLTree() {
        this.root = null;
    }

    // Helper function to get the height of a node
    private int height(AVLNode node) {
        return (node != null) ? node.height : 0;
    }

    // Helper function to get the balance factor of a node
    private int getBalance(AVLNode node) {
        return (node != null) ? height(node.left) - height(node.right) : 0;
    }

    // Helper function to update the height of a node
    private void updateHeight(AVLNode node) {
        if (node != null) {
            node.height = Math.max(height(node.left), height(node.right)) + 1;
        }
    }

    // Rotation functions
    private AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        updateHeight(y);
        updateHeight(x);

        return x;
    }

    private AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // Insertion in AVL Tree
    public void insert(int val) {
        root = insertRec(root, val);
    }

    private AVLNode insertRec(AVLNode root, int val) {
        if (root == null) {
            return new AVLNode(val);
        }

        if (val < root.val) {
            root.left = insertRec(root.left, val);
        } else if (val > root.val) {
            root.right = insertRec(root.right, val);
        } else {
            // Duplicate values are not allowed in AVL tree
            return root;
        }

        // Update height of the current node
        updateHeight(root);

        // Get the balance factor to check if the AVL property is violated
        int balance = getBalance(root);

        // Perform rotations if necessary to fix the AVL property
        // Left Left Case
        if (balance > 1 && val < root.left.val) {
            return rotateRight(root);
        }
        // Right Right Case
        if (balance < -1 && val > root.right.val) {
            return rotateLeft(root);
        }
        // Left Right Case
        if (balance > 1 && val > root.left.val) {
            root.left = rotateLeft(root.left);
            return rotateRight(root);
        }
        // Right Left Case
        if (balance < -1 && val < root.right.val) {
            root.right = rotateRight(root.right);
            return rotateLeft(root);
        }

        return root;
    }

    // Searching in AVL Tree
    public boolean search(int val) {
        return searchRec(root, val);
    }

    private boolean searchRec(AVLNode root, int val) {
        if (root == null || root.val == val) {
            return root != null;
        }

        if (val < root.val) {
            return searchRec(root.left, val);
        } else {
            return searchRec(root.right, val);
        }
    }

    // Deletion in AVL Tree
    public void delete(int val) {
        root = deleteRec(root, val);
    }

    private AVLNode deleteRec(AVLNode root, int val) {
        // Standard BST delete operation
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

        // Update height of the current node
        updateHeight(root);

        // Get the balance factor to check if the AVL property is violated
        int balance = getBalance(root);

        // Perform rotations if necessary to fix the AVL property
        // Left Left Case
        if (balance > 1 && getBalance(root.left) >= 0) {
            return rotateRight(root);
        }
        // Left Right Case
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = rotateLeft(root.left);
            return rotateRight(root);
        }
        // Right Right Case
        if (balance < -1 && getBalance(root.right) <= 0) {
            return rotateLeft(root);
        }
        // Right Left Case
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rotateRight(root.right);
            return rotateLeft(root);
        }

        return root;
    }

    private int minValue(AVLNode root) {
        int minValue = root.val;
        while (root.left != null) {
            minValue = root.left.val;
            root = root.left;
        }
        return minValue;
    }
}
