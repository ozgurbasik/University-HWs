package HW1;
import java.util.*;
import java.util.Scanner;

//-----------------------------------------------------
// Title: Route Finder & Time Calculator
// Author: Özgür BASIK
// ID: 14662039292
// Section: 2
// Assignment: 1
// Description: This class finds optimal route for minimum amount of time
//-----------------------------------------------------

class Q1{
    public int V;
    public LinkedList<Integer>[] adjList;

    public Q1(int V) {
        //--------------------------------------------------------
        // Summary: Create an V numbered lexicograph
        // Precondition: Vertex numbers start from 1
        // Postcondition: Graph is set
        //--------------------------------------------------------
        this.V = V;
        adjList = new LinkedList[V + 1]; 
        for (int i = 1; i <= V; i++) { 
            adjList[i] = new LinkedList<>();
        }
    }
    

    public void addEdge(int src, int dest) {
        adjList[src].add(dest);
        adjList[dest].add(src); 
    }

    public List<Integer> shortestPath(int start, int end) {
        //--------------------------------------------------------
        // Summary: Findes the shortest path between 2 Vertexes
        // Precondition: 2 indexes are given
        // Postcondition: returns the path
        //--------------------------------------------------------        
        boolean[] visited = new boolean[V + 1];
        int[] prev = new int[V + 1];
        Arrays.fill(prev, -1);

        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int current = queue.poll();

            if (current == end) {
                // Reconstruct the path
                List<Integer> path = new ArrayList<>();
                while (current != -1) {
                    path.add(current);
                    current = prev[current];
                }
                Collections.reverse(path);
                return path;
            }

            for (int neighbor : adjList[current]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    prev[neighbor] = current;
                    queue.add(neighbor);
                }
            }
        }

        // No path found
        return new ArrayList<>();
    }

 
        public static int TotalTime(Q1 graph, List<Integer> path, int travelTimeBetweenIslands, int waitingTimeAtPorts) {
        //--------------------------------------------------------
        // Summary: findes the amount of time spent traveling
        // Precondition: dependencies are in order
        // Postcondition: gives the time spent
        //--------------------------------------------------------       
        int totalTime = 0;
        int currentIsland = path.get(0); // Starting island
    
        for (int i = 1; i < path.size(); i++) {
            int nextIsland = path.get(i);
    
            // Calculate travel time between islands
            int travelTime = travelTimeBetweenIslands;
    
            // Check if waiting time at ports is necessary
            int newTime = totalTime % (2 * waitingTimeAtPorts);
            if (newTime >= waitingTimeAtPorts) {
                travelTime += 2 * waitingTimeAtPorts - newTime;
            }
    
            totalTime += travelTime; // Update total time
            currentIsland = nextIsland; // Move to the next island
        }
        
        return totalTime;
    }
    
        

    public static void main(String args[]){
        System.out.println("Start");
        Scanner s = new Scanner(System.in);
        int N , M , T , C;
        N = s.nextInt(); //Number of Verterx
        M = s.nextInt(); // Number of Connections
        T = s.nextInt(); // Phase change time
        C = s.nextInt(); // Travel time
        Q1 graph = new Q1(N);
        int[] connetions = new int[M * 2];

        //Get Connections between islands
        int count = 0;
        for(int i = 0; i < M * 2; i++){
               connetions[count] = s.nextInt();
                count++;
        }

        //Get start and finish islands
        int startVertex = s.nextInt();
        int endVertex = s.nextInt();

        //Set Connections between islands
        count = 0;
        for(int i = 0; i < M; i++){
            graph.addEdge(connetions[count], connetions[count+1]);
            count+=2;
        }

        List<Integer> shortestPath = graph.shortestPath(startVertex, endVertex);

        // Number of islands visited
        int shortestPathsize = shortestPath.size();
        System.out.println(shortestPathsize);

        // Each islands visited
        for (Integer element : shortestPath) {
            System.out.print(element + " ");
        }
        System.out.println("");

        int routes_taken = shortestPathsize - 1;    
        
        int totalTime = graph.TotalTime(graph, shortestPath, C, T);
        System.out.println(totalTime);
        s.close();
    }
}
