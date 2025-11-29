import java.util.Random;
public class Main {
    public static void main(String[] args) {
        // Create BST
        BinarySearchTree bst = new BinarySearchTree();
        BinarySearchTree bst1 = new BinarySearchTree();
        BinarySearchTree bst2 = new BinarySearchTree();
        RedBlackTree rbt = new RedBlackTree();
        RedBlackTree rbt1 = new RedBlackTree();
        RedBlackTree rbt2 = new RedBlackTree();
        CircularDoublyLinkedList LL = new CircularDoublyLinkedList();
        CircularDoublyLinkedList LL1 = new CircularDoublyLinkedList();
        CircularDoublyLinkedList LL2 = new CircularDoublyLinkedList();

        Random rand = new Random();
        for (int i = 0; i < 10000; i++) {
            int randomNum = rand.nextInt(-9999999,9999999);
            bst.insert(randomNum);
            rbt.insert(randomNum);
            LL.insert(randomNum);
        }
        for (int i = 0; i < 100000; i++) {
            int randomNum = rand.nextInt(-9999999,9999999);
            bst1.insert(randomNum);
            rbt1.insert(randomNum);
            LL1.insert(randomNum);
        }
        for (int i = 0; i < 1000000; i++) {
            int randomNum = rand.nextInt(-9999999,9999999);
            bst2.insert(randomNum);
            rbt2.insert(randomNum);
            LL2.insert(randomNum);
        }
        // Generate and search for specific numbers in BST
        int[] searchNumbers = {10000,100000,1000000};
        for (int num : searchNumbers) {
            long startTime = System.nanoTime();
            boolean found = bst.search(num);
            long endTime = System.nanoTime();
            long executionTime = endTime - startTime;
            System.out.print("Number " + num + " found in BST: " + found + " ");
            System.out.print("Execution time for searching " + num + ": " + executionTime + " nanoseconds");
            System.out.println();
        }
        System.out.println();
        for (int num : searchNumbers) {
            long startTime = System.nanoTime();
            boolean found = bst1.search(num);
            long endTime = System.nanoTime();
            long executionTime = endTime - startTime;
            System.out.print("Number " + num + " found in BST1: " + found + " ");
            System.out.print("Execution time for searching " + num + ": " + executionTime + " nanoseconds");
            System.out.println();
        }
        System.out.println();
        for (int num : searchNumbers) {
            long startTime = System.nanoTime();
            boolean found = bst2.search(num);
            long endTime = System.nanoTime();
            long executionTime = endTime - startTime;
            System.out.print("Number " + num + " found in BST2: " + found + " ");
            System.out.print("Execution time for searching " + num + ": " + executionTime + " nanoseconds");
            System.out.println();
        }
        System.out.println();
        for (int num : searchNumbers) {
            long startTime = System.nanoTime();
            boolean found = rbt.search(num);
            long endTime = System.nanoTime();
            long executionTime = endTime - startTime;
            System.out.print("Number " + num + " found in RBT: " + found + " ");
            System.out.print("Execution time for searching " + num + ": " + executionTime + " nanoseconds");
            System.out.println();
        }
        System.out.println();
        for (int num : searchNumbers) {
            long startTime = System.nanoTime();
            boolean found = rbt1.search(num);
            long endTime = System.nanoTime();
            long executionTime = endTime - startTime;
            System.out.print("Number " + num + " found in RBT1: " + found + " ");
            System.out.print("Execution time for searching " + num + ": " + executionTime + " nanoseconds");
            System.out.println();
        }
        System.out.println();
        for (int num : searchNumbers) {
            long startTime = System.nanoTime();
            boolean found = rbt2.search(num);
            long endTime = System.nanoTime();
            long executionTime = endTime - startTime;
            System.out.print("Number " + num + " found in RBT2: " + found + " ");
            System.out.print("Execution time for searching " + num + ": " + executionTime + " nanoseconds");
            System.out.println();
        }
        System.out.println();
        for (int num : searchNumbers) {
            long startTime = System.nanoTime();
            boolean found = LL.search(num);
            long endTime = System.nanoTime();
            long executionTime = endTime - startTime;
            System.out.print("Number " + num + " found in LinkedList: " + found + " ");
            System.out.print("Execution time for searching " + num + ": " + executionTime + " nanoseconds");
            System.out.println();
        }
        System.out.println();
        for (int num : searchNumbers) {
            long startTime = System.nanoTime();
            boolean found = LL1.search(num);
            long endTime = System.nanoTime();
            long executionTime = endTime - startTime;
            System.out.print("Number " + num + " found in LinkedList1: " + found + " ");
            System.out.print("Execution time for searching " + num + ": " + executionTime + " nanoseconds");
            System.out.println();
        }
        System.out.println();
        for (int num : searchNumbers) {
            long startTime = System.nanoTime();
            boolean found = LL2.search(num);
            long endTime = System.nanoTime();
            long executionTime = endTime - startTime;
            System.out.print("Number " + num + " found in LinkedList2: " + found + " ");
            System.out.print("Execution time for searching " + num + ": " + executionTime + " nanoseconds");
            System.out.println();
        }
        System.out.println();
        long startTimeBST_10000 = System.nanoTime();
        bst2.delete(10000);
        long endTimeBST_10000 = System.nanoTime();
        long executionTimeBST_10000 = endTimeBST_10000 - startTimeBST_10000;

        long startTimeRBT_10000 = System.nanoTime();
        rbt2.delete(10000);
        long endTimeRBT_10000 = System.nanoTime();
        long executionTimeRBT_10000 = endTimeRBT_10000 - startTimeRBT_10000;

        // Record execution time for deleting 100000
        long startTimeBST2_100000 = System.nanoTime();
        bst2.delete(100000);
        long endTimeBST2_100000 = System.nanoTime();
        long executionTimeBST2_100000 = endTimeBST2_100000 - startTimeBST2_100000;

        long startTimeRBT2_100000 = System.nanoTime();
        rbt2.delete(100000);
        long endTimeRBT2_100000 = System.nanoTime();
        long executionTimeRBT2_100000 = endTimeRBT2_100000 - startTimeRBT2_100000;

        long startTimeCircularList_10000 = System.nanoTime();
        LL2.delete(10000);
        long endTimeCircularList_10000 = System.nanoTime();
        long executionTimeCircularList_10000 = endTimeCircularList_10000 - startTimeCircularList_10000;

        long startTimeCircularList_100000 = System.nanoTime();
        LL2.delete(100000);
        long endTimeCircularList_100000 = System.nanoTime();
        long executionTimeCircularList_100000 = endTimeCircularList_100000 - startTimeCircularList_100000;

        // Report execution times
        System.out.println("BST Deletion Time for 10000: " + executionTimeBST_10000 + " nanoseconds");
        System.out.println("RBT Deletion Time for 10000: " + executionTimeRBT_10000 + " nanoseconds");
        System.out.println("Circular Doubly Linked List Deletion Time for 10000: " + executionTimeCircularList_10000 + " nanoseconds");
        System.out.println("BST Deletion Time for 100000: " + executionTimeBST2_100000 + " nanoseconds");
        System.out.println("RBT Deletion Time for 100000: " + executionTimeRBT2_100000 + " nanoseconds");
        System.out.println("Circular Doubly Linked List Deletion Time for 100000: " + executionTimeCircularList_100000 + " nanoseconds");

    }
}


