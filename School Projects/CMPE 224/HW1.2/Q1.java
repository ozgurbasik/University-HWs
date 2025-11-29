//-----------------------------------------------------
// Title: Q1
// Author: Özgür Basık , Anıl Aydemir
// ID: 14662039292 , 23177131230
// Section: 3
// Assignment: 1
// Description: BFS Algo and Tests
//-----------------------------------------------------


import java.util.*;

public class Q1
 {
    

    private static int[] bfs(int start, List<List<Integer>> graph, int n) {
    //--------------------------------------------------------
    // Summary: BFS distance function to calculate ALL posible distances from start and end nodes
    // Precondition: start end destination nodes are in graph is initialized
    // Postcondition: The distamces of the variable is set
    //--------------------------------------------------------
        int[] distances = new int[n + 1];
        Arrays.fill(distances, -1); // Initialize distances to -1
        distances[start] = 0;
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        
        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int neighbor : graph.get(current)) {
                if (distances[neighbor] == -1) { // Not visited
                    distances[neighbor] = distances[current] + 1;
                    queue.add(neighbor);
                }
            }
        }
        
        return distances;
    }
    
    public static void ConnectRoads(int n, int m, int x, int y, int[][] roads) {
    //--------------------------------------------------------
    // Summary: By looking at the distances to its neighbors we calculate the roads we can construct
    // Precondition: inputs are int roads are 2d list
    // Postcondition: graph initialized
    //--------------------------------------------------------
        
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        
        
        for (int[] road : roads) {
            int a = road[0];
            int b = road[1];
            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        // Calculate distances from X and Y
        int[] distanceFromX = bfs(x, graph, n);
        int[] distanceFromY = bfs(y, graph, n);
        
        int dXY = distanceFromX[y]; // Current distance between X and Y
        List<int[]> validPairs = new ArrayList<>();

        // Check all pairs (A, B)
        for (int a = 1; a <= n; a++) {
            for (int b = a + 1; b <= n; b++) {
                if (!graph.get(a).contains(b)) { // Not directly connected
                    int dXa = distanceFromX[a];
                    int dXb = distanceFromX[b];
                    int dYa = distanceFromY[a];
                    int dYb = distanceFromY[b];
                    
                    // New distances to check
                    int newDistanceXY = Math.min(dXY, Math.min(dXa + 1 + dYb, dXb + 1 + dYa));
                    
                    if (newDistanceXY == dXY) { // If distance doesn't decrease
                        validPairs.add(new int[]{a, b});
                    }
                }
            }
        }

        // Output the results
        if (!validPairs.isEmpty()) {
            System.out.println(validPairs.size());
            for (int[] pair : validPairs) {
                System.out.println(pair[0] + " " + pair[1]);
            }
        } else {
            System.out.println(-1);
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read input
        int n1 = scanner.nextInt(); // Number of landmarks
        int m1 = scanner.nextInt(); // Number of roads
        int x1 = scanner.nextInt(); // Home landmark
        int y1 = scanner.nextInt(); // Central landmark

        int[][] roads1 = new int[m1][2];
        for (int i = 0; i < m1; i++) {
            roads1[i][0] = scanner.nextInt(); // Start of road
            roads1[i][1] = scanner.nextInt(); // End of road
        }

        // Call the ConnectRoads method with the input values
        ConnectRoads(n1, m1, x1, y1, roads1);
        
        scanner.close();
    }
}
        /* 
        // Test case 1
        System.out.println("\nTest Case 2:");
        int n2 = 6, m2 = 5, x2 = 1, y2 = 6;
        int[][] roads2 = {
            {1, 2},
            {2, 3},
            {3, 4},
            {4, 5},
            {5, 1}
        };
        ConnectRoads(n2, m2, x2, y2, roads2);
        
        // Test case 2
        System.out.println("\nTest Case 3:");
        int n3 = 4, m3 = 2, x3 = 2, y3 = 4;
        int[][] roads3 = {
            {1, 2},
            {2, 3}
        };
        ConnectRoads(n3, m3, x3, y3, roads3);
        */
        