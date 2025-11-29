//-----------------------------------------------------
// Title: Q1
// Author: Özgür Basık
// ID: 14662039292
// Section: 3
// Assignment: 2
//-----------------------------------------------------

import java.util.*;

public class Q1 {

//--------------------------------------------------------
// Summary:
// - Implements Dijkstra's algorithm to find the shortest path to parking slots with a fee.
// - Takes into account available free slots at bus stops or parking stations and updates them when a vehicle arrives.
// - Returns the minimum cost for parking a vehicle based on the shortest path and the parking fee.
// - Tracks and processes each vehicle's request for parking in a dynamic graph with varying edge weights (distances).
// - Handles test cases with multiple vehicles, slot availability, and different parking fees.
// - Outputs the minimum cost for each vehicle, or -1 if no parking slots are available.
//--------------------------------------------------------

    public static class Edge {
        int to, weight;
        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public static class Node implements Comparable<Node> {
        int vertex, dist;
        Node(int vertex, int dist) {
            this.vertex = vertex;
            this.dist = dist;
        }

        public int compareTo(Node other) {
            return Integer.compare(this.dist, other.dist);
        }
    }

    // Dijkstra's algorithm to find minimum cost parking slot
    public static int findMinCostParking(int n, List<List<Edge>> graph, int[] free_slots, int parkingFee) {
        // If no slots are free
        if (Arrays.stream(free_slots, 1, free_slots.length).sum() == 0) return -1;

        // Distances to all nodes from source (node 1)
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[1] = 0;

        // Priority queue for Dijkstra
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.offer(new Node(1, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();

            // If we've found a slot with free capacity
            if (free_slots[current.vertex] > 0) {
                free_slots[current.vertex]--;
                return current.dist + parkingFee;
            }

            // If current distance is greater than known distance, skip
            if (current.dist > dist[current.vertex]) continue;

            // Explore neighbors
            for (Edge edge : graph.get(current.vertex)) {
                int newDist = current.dist + edge.weight;
                if (newDist < dist[edge.to]) {
                    dist[edge.to] = newDist;
                    pq.offer(new Node(edge.to, newDist));
                }
            }
        }

        // No parking slot found
        return -1;
    }

    // Method to run manual test cases
    public static void runTestCase(int n, int m, int f, int[] slots, int[][] edges, int k) {
        // Create adjacency list to represent graph
        List<List<Edge>> graph = new ArrayList<>(n+1);
        for(int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        // Add edges
        for(int[] edge : edges) {
            graph.get(edge[0]).add(new Edge(edge[1], edge[2]));
            graph.get(edge[1]).add(new Edge(edge[0], edge[2])); // Undirected graph
        }

        // Create a copy of slots to modify
        int[] free_slots = new int[n+1];
        System.arraycopy(slots, 0, free_slots, 1, slots.length);

        // Output array to store minimum costs
        int[] result = new int[k];

        // Process each vehicle
        for(int vehicle = 1; vehicle <= k; vehicle++) {
            int minCost = findMinCostParking(n, graph, free_slots, f);
            result[vehicle-1] = minCost;
        }

        // Print results
        System.out.print("Test Case Results: ");
        for(int cost : result) {
            System.out.print(cost + " ");
        }
        System.out.println("\n");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Read input parameters
        int n = scanner.nextInt(); // number of nodes
        int m = scanner.nextInt(); // number of edges
        int f = scanner.nextInt(); // parking fee

        // Read slot capacities
        int[] free_slots = new int[n+1];
        for(int i = 1; i <= n; i++) {
            free_slots[i] = scanner.nextInt();
        }

        // Create adjacency list to represent graph
        List<List<Edge>> graph = new ArrayList<>(n+1);
        for(int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        // Read edges
        for(int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            int w = scanner.nextInt();
            graph.get(u).add(new Edge(v, w));
            graph.get(v).add(new Edge(u, w));
        }

        // Number of vehicles
        int k = scanner.nextInt();

        // Output array to store minimum costs
        int[] result = new int[k];

        // Process each vehicle
        for(int vehicle = 1; vehicle <= k; vehicle++) {
            int minCost = findMinCostParking(n, graph, free_slots, f);
            result[vehicle-1] = minCost;
        }

        // Print results
        for(int cost : result) {
            System.out.print(cost + " ");
        }
        scanner.close();
        /*
        // Test Case 1: Single Slot with Limited Capacity
        System.out.println("Test Case 2: Single Slot with Limited Capacity");
        runTestCase(
            3,  // n (number of nodes)
            2,  // m (number of edges)
            15, // f (parking fee)
            new int[]{1, 0, 0},  // slot capacities
            new int[][]{  // edges
                {1, 2, 3},
                {2, 3, 4}
            },
            2   // number of vehicles
        );

        // Test Case 2: Multiple Paths with Different Costs
        System.out.println("Test Case 3: Multiple Paths with Different Costs");
        runTestCase(
            4,  // n (number of nodes)
            5,  // m (number of edges)
            25, // f (parking fee)
            new int[]{2, 1, 2, 1},  // slot capacities
            new int[][]{  // edges
                {1, 2, 1},
                {1, 3, 2},
                {2, 4, 3},
                {3, 4, 1},
                {2, 3, 2}
            },
            4   // number of vehicles
        );

        // Test Case 3: No Available Slots
        System.out.println("Test Case 4: No Available Slots");
        runTestCase(
            3,  // n (number of nodes)
            2,  // m (number of edges)
            30, // f (parking fee)
            new int[]{0, 0, 0},  // slot capacities
            new int[][]{  // edges
                {1, 2, 5},
                {2, 3, 5}
            },
            3   // number of vehicles
        );

        // Test Case 4: Large Graph with Multiple Paths
        System.out.println("Test Case 5: Large Graph with Multiple Paths");
        runTestCase(
            6,  // n (number of nodes)
            7,  // m (number of edges)
            40, // f (parking fee)
            new int[]{2, 1, 3, 1, 2, 1},  // slot capacities
            new int[][]{  // edges
                {1, 2, 2},
                {1, 3, 3},
                {2, 4, 1},
                {3, 4, 2},
                {4, 5, 3},
                {4, 6, 2},
                {5, 6, 1}
            },
            8   // number of vehicles
        );
        */
    }
}