package HW1;


import java.util.*;

public class Q2 {
    
    // Graph representation of city connections
    static List<Integer>[] cityConnections;

    public static void main(String[] args) {

    //--------------------------------------------------------
    // Summary: Main method to read input, build the graph, and find the final tour
    // Precondition: The input must be provided in the specified format. The graph representation of city connections
    // Postcondition: The final tour is printed to the console
    //--------------------------------------------------------

        Scanner s = new Scanner(System.in);
        
        // Read the number of cities and connections
        int Vertexes = s.nextInt();
        int Connections = s.nextInt();

        int[] connections = new int[Connections * 2];

        // Get Connections between cities
        int count = 0;
        for(int i = 0; i < Connections * 2; i++){
             connections[count] = s.nextInt();
             count++;
        }

        // Read the starting city and the city to include in the tour
        int startIndex = s.nextInt();
        int indexToInclude = s.nextInt();
        s.close();


        // Initialize the cityConnections graph
        cityConnections = new List[Vertexes + 1];
        for (int i = 1; i <= Vertexes; i++) {
            cityConnections[i] = new ArrayList<>();
        }


        // Set Connections between cities
        count = 0;
        for(int i = 0; i < Connections; i++){
            cityConnections[connections[count]].add(connections[count+1]);
            cityConnections[connections[count+1]].add(connections[count]);
            count+=2;
        }

        // Find the path from the starting city to the city to include
        List<Integer> pathToInclude = bfs(startIndex, indexToInclude);
        //System.out.println("Path from starting city to city to include: " + pathToInclude); 
        // For Testing...

        try {
            // Remove the edge between starting city and included city in the graph
            int includedCity = pathToInclude.get(pathToInclude.size() - 1);
            cityConnections[startIndex].remove(Integer.valueOf(includedCity));
            cityConnections[includedCity].remove(Integer.valueOf(startIndex));
        } catch (IndexOutOfBoundsException e) {
            //System.out.println("No connection between starting city and included city."); 
            //For Testing...
        }        

        // Remove the city to include from the graph
        int removedCity = pathToInclude.get(1); // Get the city to remove (the middle vertex)
        List<Integer>[] modifiedGraph = removeVertex(cityConnections, removedCity);
        

        // Find the path from the city to include back to the starting city
        List<Integer> pathToStart = bfs(indexToInclude, startIndex, modifiedGraph);
        //System.out.println("Path from city to include back to starting city: " + pathToStart);
        // For Testing...

        // Combine the two paths into a single tour
        List<Integer> finalTour = new ArrayList<>();
        finalTour.addAll(pathToInclude);
        finalTour.addAll(pathToStart.subList(1, pathToStart.size()));

        // Print the final tour
        Collections.sort(finalTour);
        for (int i = 1; i < finalTour.size(); i++) {
            System.out.print(finalTour.get(i) + " ");
        }
    }

    // Breadth-First Search (BFS) algorithm to find the path
    static List<Integer> bfs(int startCity, int targetCity) {
        Queue<List<Integer>> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        
        List<Integer> initialPath = new ArrayList<>();
        initialPath.add(startCity);
        queue.offer(initialPath);
        
        while (!queue.isEmpty()) {
            List<Integer> currentPath = queue.poll();
            int currentCity = currentPath.get(currentPath.size() - 1);
            
            if (currentCity == targetCity) {
                return currentPath;
            }
            
            visited.add(currentCity);
            
            for (int neighbor : cityConnections[currentCity]) {
                if (!visited.contains(neighbor)) {
                    List<Integer> newPath = new ArrayList<>(currentPath);
                    newPath.add(neighbor);
                    queue.offer(newPath);
                }
            }
        }
        
        // If no path is found, return an empty list
        return new ArrayList<>();
    }

    // Breadth-First Search (BFS) algorithm to find the path in a modified graph
    static List<Integer> bfs(int startCity, int targetCity, List<Integer>[] graph) {

    //--------------------------------------------------------
    // Summary: BFS algorithm to find the path from the start city to the included city
    // Precondition: start city to the included city must be valid cities within the graph
    // Postcondition: Returns start city to the included city avoiding the cities in avoidCities
    //--------------------------------------------------------

        Queue<List<Integer>> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        
        List<Integer> initialPath = new ArrayList<>();
        initialPath.add(startCity);
        queue.offer(initialPath);
        
        while (!queue.isEmpty()) {
            List<Integer> currentPath = queue.poll();
            int currentCity = currentPath.get(currentPath.size() - 1);
            
            if (currentCity == targetCity) {
                return currentPath;
            }
            
            visited.add(currentCity);
            
            for (int neighbor : graph[currentCity]) {
                if (!visited.contains(neighbor)) {
                    List<Integer> newPath = new ArrayList<>(currentPath);
                    newPath.add(neighbor);
                    queue.offer(newPath);
                }
            }
        }
        
        // If no path is found, return an empty list
        return new ArrayList<>();
    }

    // Method to remove a vertex and its incident edges from the graph
    static List<Integer>[] removeVertex(List<Integer>[] graph, int vertex) {
        List<Integer>[] modifiedGraph = new List[graph.length];
        for (int i = 1; i < graph.length; i++) {
            modifiedGraph[i] = new ArrayList<>();
            for (int neighbor : graph[i]) {
                if (neighbor != vertex) {
                    modifiedGraph[i].add(neighbor);
                }
            }
        }
        return modifiedGraph;
    }
}
