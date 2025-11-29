package HW3.Q1;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

public class HW3_Q1_solution {
    
    private boolean[] marked;
    private Queue<Edge> mst;
    private PriorityQueue<Edge> pq;
    private int totalWeight;

    // Edge class to represent edges in the PriorityQueue
    private static class Edge {
        int vertex1;
        int vertex2;
        int weight;

        Edge(int vertex1, int vertex2, int weight) {
            this.vertex1 = vertex1;
            this.vertex2 = vertex2;
            this.weight = weight;
        }
    }

    public void LazyPrimsMST(Valuefinder graph) {
        int numberOfVertices = graph.getVertices().size();
        marked = new boolean[numberOfVertices];
        mst = new LinkedList<>();
        pq = new PriorityQueue<>(Comparator.comparingInt(edge -> edge.weight));
        totalWeight = 0;

        // Start with an arbitrary vertex (0 in this case)
        visit(graph, 0);

        while (!pq.isEmpty()) {
            Edge edge = pq.poll();
            int v1 = edge.vertex1;
            int v2 = edge.vertex2;
            if (marked[v1] && marked[v2]) continue;

            // Add edge to MST
            mst.add(edge);
            totalWeight += edge.weight;

            // Visit the vertex that has not been visited
            if (!marked[v1]) visit(graph, v1);
            if (!marked[v2]) visit(graph, v2);
        }
    }

    private void visit(Valuefinder graph, int vertex) {
        marked[vertex] = true;
        for (Map.Entry<Integer, Integer> neighbor : graph.getEdges(vertex).entrySet()) {
            if (!marked[neighbor.getKey()]) {
                pq.offer(new Edge(vertex, neighbor.getKey(), neighbor.getValue()));
            }
        }
    }

    public Iterable<Edge> edges() {
        return mst;
    }

    public int weight() {
        return totalWeight;
    }

    public static void main(String[] args) {
        // Create an instance of the graph
        Valuefinder graph = new Valuefinder();
        graph.UndirectedWeightedGraph();
        graph.createGraph(graph, FileRead.readFile("HW3\\Q1\\HW3_Q1.txt"));
        graph.display();

        // Calculate the MST using Lazy Prim's algorithm
        HW3_Q1_solution mst = new HW3_Q1_solution();
        mst.LazyPrimsMST(graph);

        // Display the MST
        System.out.println("\nThe Minimum Spanning Tree Path");
        for (Edge edge : mst.edges()) {
            System.out.println(edge.vertex1 + " " + edge.vertex2 + " " + edge.weight);
        }

        // Display the total weight of the MST
        System.out.println("The Minimum Spanning Tree value= " + mst.weight());
    }
}
