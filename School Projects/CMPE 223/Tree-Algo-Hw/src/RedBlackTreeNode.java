class RedBlackTreeNode {
    int val;
    RedBlackTreeNode parent, left, right;
    int color;  // 0 for black, 1 for red

    public RedBlackTreeNode(int val) {
        this.val = val;
        this.parent = this.left = this.right = null;
        this.color = 1;  // New nodes are always red
    }
}