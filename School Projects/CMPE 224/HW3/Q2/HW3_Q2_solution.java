package HW3.Q2;

import java.util.*;

public class HW3_Q2_solution {

    public static class Node {
        int vertex;
        int distance;

        Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    public static List<Integer> dijkstra(Valuefinder graph, int start, int end) {
        int maxVertex = Collections.max(graph.getVertices());
        int[] dist = new int[maxVertex + 1];
        int[] prev = new int[maxVertex + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);

        dist[start] = 0;
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.distance));
        pq.offer(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;
            int distU = current.distance;

            if (distU > dist[u]) continue;

            for (Map.Entry<Integer, Integer> neighbor : graph.getEdges(u).entrySet()) {
                int v = neighbor.getKey();
                int weight = neighbor.getValue();

                int distV = distU + weight;
                if (distV < dist[v]) {
                    dist[v] = distV;
                    prev[v] = u;
                    pq.offer(new Node(v, distV));
                }
            }
        }

        List<Integer> path = new LinkedList<>();
        for (int at = end; at != -1; at = prev[at]) {
            path.add(0, at);
        }

        if (path.get(0) != start) {
            return new LinkedList<>(); // No path found
        }

        return path;
    }

    public static void main(String[] args) {
        // Read the graph from file
        Valuefinder graph = new Valuefinder();
        graph.DirectedWeightedGraph();
        graph.createGraph(graph, FileRead.readFile("HW3/Q2/HW3_Q2.txt"));

        // Display the graph
        graph.display();

        // Find the shortest paths using Dijkstra's algorithm
        int startVertex = 0;
        int[] endVertices = {1, 2, 3};

        System.out.println("\nThe result:");
        for (int endVertex : endVertices) {
            List<Integer> shortestPath = dijkstra(graph, startVertex, endVertex);
            if (shortestPath.size() > 1) {
                int totalWeight = 0;
                StringBuilder pathStr = new StringBuilder();

                for (int i = 0; i < shortestPath.size(); i++) {
                    pathStr.append(shortestPath.get(i));
                    if (i < shortestPath.size() - 1) {
                        pathStr.append(" ");
                        totalWeight += graph.getEdges(shortestPath.get(i)).get(shortestPath.get(i + 1));
                    }
                }

                System.out.println(pathStr.toString() + " " + totalWeight);
            } else {
                System.out.println("No path found from " + startVertex + " to " + endVertex);
            }
        }
    }
}
