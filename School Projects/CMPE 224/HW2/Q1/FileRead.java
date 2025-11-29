package HW2.Q1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileRead {
    public static int[][] readFile(String filename) {
        int[][] graphData = null;
        try {
            int V = 0, E = 0; // Initialize V and E
            File file = new File(filename);
            Scanner scanner = new Scanner(file);

            // Read the number of vertices (V)
            if (scanner.hasNextLine()) {
                V = Integer.parseInt(scanner.nextLine().trim());
            }

            // Read the number of edges (E)
            if (scanner.hasNextLine()) {
                E = Integer.parseInt(scanner.nextLine().trim());
            }

            // Print the number of vertices (V) and edges (E)
            System.out.println(" V=" + V);
            System.out.println("E=" + E);

            // Initialize graph data array based on the number of edges (E)
            graphData = new int[E][2];

            // Read the edges and populate the graph data array
            for (int i = 0; i < E; i++) {
                String[] edge = scanner.nextLine().split(" ");
                graphData[i][0] = Integer.parseInt(edge[0]);
                graphData[i][1] = Integer.parseInt(edge[1]);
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
