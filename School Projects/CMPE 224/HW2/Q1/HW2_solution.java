

import java.util.*;

public class HW2_solution {
    public static void main(String[] args) {
        // Read graph data from the file
        int[][] graphData = FileRead.readFile("HW2_Q1_text.txt");
    
        // Check if the file was read successfully
        if (graphData == null) {
            System.out.println("Error reading file.");
            return;
        }
    
        for (int[] edge : graphData) {
            System.out.println(edge[0] + " " + edge[1]);
        }
        System.out.println("");
        System.out.println("Start point:");
    
        // Get the start point from the user
        int start = Valuefinder.getStartingPoint();
    
        // Create the graph using the graph data
        DirectGraph graph = createGraph(graphData);
    
        // Find and print the two-step forward connections from the start point
        findTwoStepForward(graph, start);
    }
    
    public static DirectGraph createGraph(int[][] graphData) {
        int V = graphData.length;
        DirectGraph graph = new DirectGraph(V);
        for (int[] edge : graphData) {
            graph.addEdge(edge[0], edge[1]);
        }
        return graph;
    }
    public static void findTwoStepForward(DirectGraph graph, int start) {
        LinkedList<Integer> adjacentVertices = graph.getAdjacentVertices(start);
        for (int v : adjacentVertices) {
            LinkedList<Integer> secondStep = graph.getAdjacentVertices(v);
            for (int next : secondStep) {
                System.out.println(start + " " + v + " " + next);
            }
        }
    }
}
