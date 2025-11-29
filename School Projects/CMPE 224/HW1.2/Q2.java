//-----------------------------------------------------
// Title: Q2
// Author: Özgür Basık , Anıl Aydemir
// ID: 14662039292 , 23177131230
// Section: 3
// Assignment: 1
// Description: DFS Algo and Tests
//-----------------------------------------------------


import java.util.*;

public class Q2
 {
        private static int dfs(int node, boolean[] visited, List<List<Integer>> graph, List<Integer> order) {
        //--------------------------------------------------------
        // Summary: DFS distance function to calculate MOST EFFICIENT distance from start and end nodes
        // Precondition: start end destination nodes are in graph is initialized
        // Postcondition: The move variable is set
        //--------------------------------------------------------
            visited[node] = true;
            order.add(node);
            int moves = 0; 
            for (int neighbor : graph.get(node)) {
                if (!visited[neighbor]) {
                    moves += dfs(neighbor, visited, graph, order) + 1; 
                }
            }
            return moves;
        }
    
        public static void minimumMoves(int m, int n, int[][] paths) {
        //--------------------------------------------------------
        // Summary: function to calculate amount of unit time to travel all nodes most efficientlly
        // Precondition: start end destination nodes are in graph is initialized
        // Postcondition: The value of the variable is set
        //--------------------------------------------------------
           
            List<List<Integer>> graph = new ArrayList<>();
            for (int i = 0; i <= m; i++) {
                graph.add(new ArrayList<>());
            }
    
            
            for (int[] path : paths) {
                int u = path[0];
                int v = path[1];
                graph.get(u).add(v);
                graph.get(v).add(u);
            }
    
            boolean[] visited = new boolean[m + 1];
            List<Integer> order = new ArrayList<>();
            int totalMoves = 0;
            int components = 0;
    
            // Explore each landmark
            for (int i = 1; i <= m; i++) {
                if (!visited[i]) {
                    List<Integer> tempOrder = new ArrayList<>();
                    int moves = dfs(i, visited, graph, tempOrder);
                    totalMoves += moves;
                    components++;
                    order.addAll(tempOrder);
                }
            }
    
        
        // Check if we visited all landmarks
        if (components > 1) {
            System.out.println(-1); // Not all landmarks can be visited
        } else {
            System.out.println(totalMoves);

        // Convert the list to an array and swap elements at index 0 and 1
        String[] orderArray = order.stream().map(String::valueOf).toArray(String[]::new);
        if (orderArray.length > 1) {
        // Swap index 0 and index 1
        String temp = orderArray[0];
        orderArray[0] = orderArray[1];
        orderArray[1] = temp;
        }

        // Print the modified order
        System.out.println(String.join(" ", orderArray));
    }

        }
    
        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            // Read input
            int m1 = scanner.nextInt(); // Number of landmarks
            int n1 = scanner.nextInt(); // Number of roads

    
            int[][] paths1 = new int[m1][2];
            for (int i = 0; i < n1; i++) {
                paths1[i][0] = scanner.nextInt(); // Start of road
                paths1[i][1] = scanner.nextInt(); // End of road
            }
    
            // Call the ConnectRoads method with the input values
            minimumMoves(m1, n1, paths1);
            
            scanner.close();
            
    /*
            // Test case 1
            System.out.println("\nTest Case 2:");
            int m2 = 6, n2 = 5;
            int[][] paths2 = {
                {1, 2},
                {2, 3},
                {3, 4},
                {4, 5},
                {5, 1}
            };
            minimumMoves(m2, n2, paths2);
    
            // Test case 2
            System.out.println("\nTest Case 3:");
            int m3 = 4, n3 = 3;
            int[][] paths3 = {
                {1, 2},
                {2, 3},
                {3, 1}
            };
            minimumMoves(m3, n3, paths3);
*/

        }
    }
    