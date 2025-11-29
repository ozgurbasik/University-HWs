package HW1;

import java.util.List;

public class Test {

    public static void main(String[] args) {
        // Create an instance of Q1 class
        Q1 graph = new Q1(5); // Assuming there are 5 vertices in the graph

        // Add edges to the graph
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 5);

        // Test case 1: Shortest path between vertices 1 and 5
        List<Integer> path1 = graph.shortestPath(1, 5);
        System.out.println("Test case 1: " + path1);

        // Test case 2: Shortest path between vertices 2 and 4
        List<Integer> path2 = graph.shortestPath(2, 4);
        System.out.println("Test case 2: " + path2);
    }
}