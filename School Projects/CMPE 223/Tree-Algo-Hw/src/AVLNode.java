class AVLNode {
    int val, height;
    AVLNode left, right;

    public AVLNode(int val) {
        this.val = val;
        this.height = 1;
        this.left = this.right = null;
    }
}
