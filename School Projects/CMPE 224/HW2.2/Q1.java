//-----------------------------------------------------
// Title: Q1
// Author: Özgür Basık , Anıl Aydemir
// ID: 14662039292 , 23177131230
// Section: 3
// Assignment: 2
//-----------------------------------------------------

import java.util.*;

public class Q1 {
    private static List<List<Integer>> graph;

    public static void initializeGraph(int a) {
        graph = new ArrayList<>(a + 1);
        graph.add(new ArrayList<>()); // dummy node at index 0
        for (int i = 1; i <= a; i++) {
            graph.add(new ArrayList<>());
        }
    }

    public static void addEdge(int from, int to) {
        graph.get(from).add(to);
    }

//--------------------------------------------------------
// Summary: Find all possible paths first
//Try blocking increasing numbers of edges until no path exists
//Consider all combinations of edges when blocking
//For each set of blocked edges, verify if ALL paths are cut
//--------------------------------------------------------


    // Check if there exists a path from start to end
    private static boolean hasPath(int start, int end, Set<String> blockedEdges) {
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            if (curr == end) return true;

            for (int next : graph.get(curr)) {
                String edge = curr + "," + next;
                if (!blockedEdges.contains(edge) && !visited.contains(next)) {
                    visited.add(next);
                    queue.offer(next);
                }
            }
        }
        return false;
    }

    // Find all paths from start to end
    private static void findAllPaths(int curr, int end, Set<String> visited, 
                                   List<String> currentPath, List<List<String>> allPaths) {
        if (curr == end) {
            allPaths.add(new ArrayList<>(currentPath));
            return;
        }

        for (int next : graph.get(curr)) {
            String edge = curr + "," + next;
            if (!visited.contains(edge)) {
                visited.add(edge);
                currentPath.add(edge);
                findAllPaths(next, end, visited, currentPath, allPaths);
                currentPath.remove(currentPath.size() - 1);
                visited.remove(edge);
            }
        }
    }

    public static int findMinCut(int a) {
        // Find all paths from 1 to a
        List<List<String>> allPaths = new ArrayList<>();
        findAllPaths(1, a, new HashSet<>(), new ArrayList<>(), allPaths);
        
        if (allPaths.isEmpty()) return 0;

        // Try blocking k edges (starting from 1) until no path exists
        int k = 1;
        while (true) {
            // Try all combinations of k edges
            List<String> allEdges = new ArrayList<>();
            for (List<String> path : allPaths) {
                for (String edge : path) {
                    if (!allEdges.contains(edge)) {
                        allEdges.add(edge);
                    }
                }
            }

            // Check if blocking k edges can cut all paths
            boolean blocked_all = false;
            for (int mask = 0; mask < (1 << allEdges.size()); mask++) {
                if (Integer.bitCount(mask) != k) continue;

                Set<String> blockedEdges = new HashSet<>();
                for (int i = 0; i < allEdges.size(); i++) {
                    if ((mask & (1 << i)) != 0) {
                        blockedEdges.add(allEdges.get(i));
                    }
                }

                if (!hasPath(1, a, blockedEdges)) {
                    blocked_all = true;
                    break;
                }
            }

            if (blocked_all) return k;
            k++;
        }
    }


    public static void runTestCase1() {
        // Test Case 1: Simple Linear Graph
        System.out.println("Test Case 1: Simple Linear Graph");
        int a = 4;
        initializeGraph(a);

        addEdge(1, 2);
        addEdge(2, 3);
        addEdge(3, 4);

        System.out.println("Minimum Cut: " + findMinCut(a));
    }

    public static void runTestCase2() {
        // Test Case 2: Graph with Multiple Paths
        System.out.println("Test Case 2: Graph with Multiple Paths");
        int a = 4;
        initializeGraph(a);

        addEdge(1, 2);
        addEdge(1, 3);
        addEdge(2, 4);
        addEdge(3, 4);
        addEdge(2, 3);

        System.out.println("Minimum Cut: " + findMinCut(a));
    }
    public static void main(String[] args) {

        /*
        // Run Test Case 1
        runTestCase1();

        // Run Test Case 2
        runTestCase2();
         */
        
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        
        initializeGraph(a);
        
        for (int i = 0; i < b; i++) {
            int from = scanner.nextInt();
            int to = scanner.nextInt();
            addEdge(from, to);
        }
        
        System.out.println(findMinCut(a));


        scanner.close();
    }
}