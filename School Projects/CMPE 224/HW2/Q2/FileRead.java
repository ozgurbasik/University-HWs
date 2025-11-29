import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileRead {
    public static int[][] readFile(String filename) {
        int[][] graphData = null;
        try {
            File file = new File(filename);
            Scanner scanner = new Scanner(file);

            int V = scanner.nextInt(); // Read the number of vertices
            int E = scanner.nextInt(); // Read the number of edges
            graphData = new int[E][2]; // Initialize the graph data array

            // Print the vertex and edge counts
            System.out.println("V=" + V);
            System.out.println("E=" + E);

            // Read the edges and populate the graph data array
            for (int i = 0; i < E; i++) {
                graphData[i][0] = scanner.nextInt();
                graphData[i][1] = scanner.nextInt();
                // Print each edge
                System.out.println(String.format("%02d", graphData[i][0]) + " " + String.format("%02d", graphData[i][1]));
            }

            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }
        return graphData;
    }
}