//-----------------------------------------------------
// Title: Q2
// Author: Özgür Basık , Anıl Aydemir
// ID: 14662039292 , 23177131230
// Section: 3
// Assignment: 2
//-----------------------------------------------------

import java.util.*;

public class Q2 {
    private static ArrayList<ArrayList<Integer>> graph;
    private static int[] prices;
    private static boolean[] visited;
    private static boolean[] inStack;
    private static int maxProfit;
    
    public static void initializeGraph(int a) {
        graph = new ArrayList<>(a + 1);
        for (int i = 0; i <= a; i++) {
            graph.add(new ArrayList<>());
        }
    }
    
    public static void addEdge(int from, int to) {
        graph.get(from).add(to);
    }

    /*
     
     */
    

//--------------------------------------------------------
// Summary: Uses a directed graph to represent possible conversions
//Implements DFS to explore all possible conversion paths
//Considers each liquid type as a potential starting point
//Handles cycles in the conversion graph
//Keeps track of maximum profit throughout all possible paths
//Returns the maximum profit found across all possibilities
//--------------------------------------------------------


    // DFS to find maximum profit considering all possible paths
    private static void dfs(int node, int startPrice) {
        visited[node] = true;
        inStack[node] = true;
        
        // Check profit if we sell at this node
        maxProfit = Math.max(maxProfit, prices[node] - startPrice);
        
        // Explore all possible conversions
        for (int next : graph.get(node)) {
            if (!visited[next]) {
                dfs(next, startPrice);
            }
            // If we find a cycle, update profit
            else if (inStack[next]) {
                maxProfit = Math.max(maxProfit, prices[next] - startPrice);
            }
        }
        
        inStack[node] = false;
    }
    
    public static int findMaxProfit(int a) {
        maxProfit = 0;
        
        // Try buying each type of liquid as starting point
        for (int start = 1; start <= a; start++) {
            visited = new boolean[a + 1];
            inStack = new boolean[a + 1];
            dfs(start, prices[start]);
        }
        
        return maxProfit;
    }

    public static void runTestCase1() {
        // Test Case 1: Simple case with no possible profit
        System.out.println("Test Case 1: Simple case with no possible profit");
        int a = 3;
        initializeGraph(a);
        prices = new int[a + 1];
        prices[1] = 100;
        prices[2] = 100;
        prices[3] = 100;

        addEdge(1, 2);
        addEdge(2, 3);

        System.out.println("Maximum Profit: " + findMaxProfit(a));
    }

    public static void runTestCase2() {
        // Test Case 2: Case with a possible profit from a cycle
        System.out.println("Test Case 2: Case with a possible profit from a cycle");
        int a = 4;
        initializeGraph(a);
        prices = new int[a + 1];
        prices[1] = 100;
        prices[2] = 200;
        prices[3] = 150;
        prices[4] = 50;

        addEdge(1, 2);
        addEdge(2, 3);
        addEdge(3, 4);
        addEdge(4, 2);  // Cycle between 2 and 4

        System.out.println("Maximum Profit: " + findMaxProfit(a));
    }
    
    public static void main(String[] args) {
        System.out.println("Start");
        Scanner scanner = new Scanner(System.in);
        int z = scanner.nextInt(); // number of test cases

        
        
        while (z-- > 0) {

        /*
        // Run Test Case 1
        runTestCase1();

        // Run Test Case 2
        runTestCase2();
         */
        
            int a = scanner.nextInt(); // number of liquid types
            int b = scanner.nextInt(); // number of possible conversions
            
            // Initialize graph and prices array
            initializeGraph(a);
            prices = new int[a + 1];
            
            // Read prices
            for (int i = 1; i <= a; i++) {
                prices[i] = scanner.nextInt();
            }
            
            // Read conversion possibilities
            for (int i = 0; i < b; i++) {
                int from = scanner.nextInt();
                int to = scanner.nextInt();
                addEdge(from, to);
            }
            
            // Find and print maximum profit
            System.out.println(findMaxProfit(a));

        }
        
        scanner.close();
    }
}