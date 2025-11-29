public class RedBlackTree {
    private RedBlackTreeNode root;

    // Helper method to perform left rotation
    private void leftRotate(RedBlackTreeNode x) {
        RedBlackTreeNode y = x.right;
        x.right = y.left;

        if (y.left != null)
            y.left.parent = x;

        y.parent = x.parent;

        if (x.parent == null)
            root = y;
        else if (x == x.parent.left)
            x.parent.left = y;
        else
            x.parent.right = y;

        y.left = x;
        x.parent = y;
    }

    // Helper method to perform right rotation
    private void rightRotate(RedBlackTreeNode y) {
        RedBlackTreeNode x = y.left;
        y.left = x.right;

        if (x.right != null)
            x.right.parent = y;

        x.parent = y.parent;

        if (y.parent == null)
            root = x;
        else if (y == y.parent.left)
            y.parent.left = x;
        else
            y.parent.right = x;

        x.right = y;
        y.parent = x;
    }

    // Helper method to fix the RB tree after a node insertion
    private void insertFixup(RedBlackTreeNode z) {
        while (z.parent != null && z.parent.color == 1) {
            if (z.parent == z.parent.parent.left) {
                RedBlackTreeNode y = z.parent.parent.right;
                if (y != null && y.color == 1) {
                    z.parent.color = 0;
                    y.color = 0;
                    z.parent.parent.color = 1;
                    z = z.parent.parent;
                } else {
                    if (z == z.parent.right) {
                        z = z.parent;
                        leftRotate(z);
                    }
                    z.parent.color = 0;
                    z.parent.parent.color = 1;
                    rightRotate(z.parent.parent);
                }
            } else {
                RedBlackTreeNode y = z.parent.parent.left;
                if (y != null && y.color == 1) {
                    z.parent.color = 0;
                    y.color = 0;
                    z.parent.parent.color = 1;
                    z = z.parent.parent;
                } else {
                    if (z == z.parent.left) {
                        z = z.parent;
                        rightRotate(z);
                    }
                    z.parent.color = 0;
                    z.parent.parent.color = 1;
                    leftRotate(z.parent.parent);
                }
            }
        }
        root.color = 0;
    }

    // Public method to insert a value into the Red-Black Tree
    public void insert(int val) {
        RedBlackTreeNode z = new RedBlackTreeNode(val);
        RedBlackTreeNode y = null;
        RedBlackTreeNode x = root;

        while (x != null) {
            y = x;
            if (z.val < x.val)
                x = x.left;
            else
                x = x.right;
        }

        z.parent = y;

        if (y == null)
            root = z;
        else if (z.val < y.val)
            y.left = z;
        else
            y.right = z;

        insertFixup(z);
    }

    // Helper method to perform in-order traversal
    private void inOrderTraversal(RedBlackTreeNode root) {
        if (root != null) {
            inOrderTraversal(root.left);
            System.out.print(root.val + " ");
            inOrderTraversal(root.right);
        }
    }

    // Public method to display the Red-Black Tree
    public void display() {
        inOrderTraversal(root);
        System.out.println();
    }

    public boolean search(int val) {
        return searchVAl(root, val);
    }

    // Helper method to perform a search in the Red-Black Tree
    private boolean searchVAl(RedBlackTreeNode root, int val) {
        while (root != null) {
            if (val == root.val) {
                return true;  // Value found
            } else if (val < root.val) {
                root = root.left;
            } else {
                root = root.right;
            }
        }
        return false;  // Value not found
    }
    public void delete(int val) {
        RedBlackTreeNode z = search(root, val);

        if (z != null) {
            deleteNode(z);
        }
    }

    // Helper method to perform a search in the Red-Black Tree
    private RedBlackTreeNode search(RedBlackTreeNode root, int val) {
        while (root != null) {
            if (val == root.val) {
                return root;  // Value found
            } else if (val < root.val) {
                root = root.left;
            } else {
                root = root.right;
            }
        }
        return null;  // Value not found
    }

    // Helper method to perform the Red-Black Tree deletion
    private void deleteNode(RedBlackTreeNode z) {
        RedBlackTreeNode y = z;
        int yOriginalColor = y.color;
        RedBlackTreeNode x;

        if (z.left == null) {
            x = z.right;
            transplant(z, z.right);
        } else if (z.right == null) {
            x = z.left;
            transplant(z, z.left);
        } else {
            y = minimum(z.right);
            yOriginalColor = y.color;
            x = y.right;

            if (y.parent == z) {
                x.parent = y;
            } else {
                transplant(y, y.right);
                y.right = z.right;
                y.right.parent = y;
            }

            transplant(z, y);
            y.left = z.left;
            y.left.parent = y;
            y.color = z.color;
        }

        if (yOriginalColor == 0) {
            deleteFixup(x);
        }
    }

    // Helper method to perform the Red-Black Tree deletion fixup
    private void deleteFixup(RedBlackTreeNode x) {
        while (x != root && x.color == 0) {
            if (x == x.parent.left) {
                RedBlackTreeNode w = x.parent.right;

                if (w.color == 1) {
                    w.color = 0;
                    x.parent.color = 1;
                    leftRotate(x.parent);
                    w = x.parent.right;
                }

                if (w.left.color == 0 && w.right.color == 0) {
                    w.color = 1;
                    x = x.parent;
                } else {
                    if (w.right.color == 0) {
                        w.left.color = 0;
                        w.color = 1;
                        rightRotate(w);
                        w = x.parent.right;
                    }

                    w.color = x.parent.color;
                    x.parent.color = 0;
                    w.right.color = 0;
                    leftRotate(x.parent);
                    x = root;
                }
            } else {
                RedBlackTreeNode w = x.parent.left;

                if (w.color == 1) {
                    w.color = 0;
                    x.parent.color = 1;
                    rightRotate(x.parent);
                    w = x.parent.left;
                }

                if (w.right.color == 0 && w.right.color == 0) {
                    w.color = 1;
                    x = x.parent;
                } else {
                    if (w.left.color == 0) {
                        w.right.color = 0;
                        w.color = 1;
                        leftRotate(w);
                        w = x.parent.left;
                    }

                    w.color = x.parent.color;
                    x.parent.color = 0;
                    w.left.color = 0;
                    rightRotate(x.parent);
                    x = root;
                }
            }
        }
        x.color = 0;
    }
    // Helper method to replace one subtree with another in the Red-Black Tree
    private void transplant(RedBlackTreeNode u, RedBlackTreeNode v) {
        if (u.parent == null) {
            root = v;
        } else if (u == u.parent.left) {
            u.parent.left = v;
        } else {
            u.parent.right = v;
        }

        if (v != null) {
            v.parent = u.parent;
        }
    }

    // Helper method to find the minimum node in the subtree rooted at a given node
    private RedBlackTreeNode minimum(RedBlackTreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

}