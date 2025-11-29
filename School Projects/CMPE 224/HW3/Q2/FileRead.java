package HW3.Q2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileRead {
    public static int[] readFile(String filename) {
        int[]connections = null;
        try {
            int V = 0,E = 0; //  Vertex and Edge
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
            System.out.println("V=" + V);
            System.out.println("E=" + E);

            connections = new int[E * 3]; // Every edge has 3 in formation start stop and load

            //Append to array
            int a = 0;
            for(int i = 0; i < E; i++){
               // System.out.println("done "+i);
                String[] edge = scanner.nextLine().split(" ");
                int  L = Integer.parseInt(edge[2]);
                int E_1 = Integer.parseInt(edge[0]);
                int E_2 = Integer.parseInt(edge[1]);
                connections[a] = E_1;
                a+=1;
                connections[a] = E_2;
                a+=1;
                connections[a] = L;
                a+=1;

            }

            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }
        return connections;
    }
}
