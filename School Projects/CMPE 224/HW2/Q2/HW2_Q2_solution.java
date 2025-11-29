import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class HW2_Q2_solution {
    public static void main(String[] args) {
        // Read graph data from the file
        int[][] graphData = FileRead.readFile("HW2_Q2_text.txt");

        // Check if the file was read successfully
        if (graphData == null) {
            System.out.println("Error reading file.");
            return;
        }
        
        // Print a new line before printing the result
        System.out.println("");
        System.out.println("Result is");

        // Create the graph using the graph data
        DirectGraph graph = createGraph(graphData);

        // Find the standard path length
        int standardLength = findStandardPathLength(graph);

        // Find and print the unfinished connections (paths with length less than the standard length)
        findUnfinishedConnections(graph, standardLength);
    }

    public static DirectGraph createGraph(int[][] graphData) {
        int V = 0;
        for (int[] edge : graphData) {
            V = Math.max(V, Math.max(edge[0], edge[1]));
        }
        DirectGraph graph = new DirectGraph(V + 1); // Add 1 to include vertex 0
        for (int[] edge : graphData) {
            graph.addEdge(edge[0], edge[1]);
        }
        return graph;
    }

    public static int findStandardPathLength(DirectGraph graph) {
        int end = graph.getVertexCount() - 1;
        List<List<Integer>> paths = new ArrayList<>();
        List<Integer> currentPath = new LinkedList<>();
        boolean[] visited = new boolean[graph.getVertexCount()];
        dfs(graph, 0, end, visited, currentPath, paths);

        // Find the standard path length
        int standardLength = Integer.MAX_VALUE;
        for (List<Integer> path : paths) {
            if (path.size() < standardLength) {
                standardLength = path.size();
            }
        }
        return standardLength;
    }

    public static void dfs(DirectGraph graph, int current, int end, boolean[] visited, List<Integer> currentPath, List<List<Integer>> paths) {
        visited[current] = true;
        currentPath.add(current);
        if (current == end) {
            paths.add(new ArrayList<>(currentPath));
        } else {
            for (int neighbor : graph.getAdjacentVertices(current)) {
                if (!visited[neighbor]) {
                    dfs(graph, neighbor, end, visited, currentPath, paths);
                }
            }
        }
        visited[current] = false;
        currentPath.remove(currentPath.size() - 1);
    }

    public static void findUnfinishedConnections(DirectGraph graph, int standardLength) {
        int end = graph.getVertexCount() - 1;
        List<List<Integer>> paths = new ArrayList<>();
        List<Integer> currentPath = new LinkedList<>();
        boolean[] visited = new boolean[graph.getVertexCount()];
        dfs(graph, 0, end, visited, currentPath, paths);

        // Print the unfinished connections (paths with length less than the standard length)
        for (List<Integer> path : paths) {
            if (path.size() < standardLength) {
                for (int n : path) {
                    System.out.print(n + " ");
                }
                System.out.println();
            }
        }
    }
}
