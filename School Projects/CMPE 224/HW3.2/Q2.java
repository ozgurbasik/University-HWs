//-----------------------------------------------------
// Title: Q2
// Author: Özgür Basık
// ID: 14662039292
// Section: 3
// Assignment: 2
//-----------------------------------------------------
import java.util.*;

public class Q2 {

//--------------------------------------------------------
// Summary: 
// - Uses a directed graph to represent bus stations and routes.
// - Implements Dijkstra's algorithm to calculate shortest paths.
// - Handles circular bus routes by wrapping the last stop to the first.
// - Tracks and updates bus locations dynamically for each iteration.
// - Considers wait times when no bus is serving a specific edge.
// - Outputs shortest path distances from Node 1 in a space-separated format.
// - Marks unreachable nodes with a value of -1.
//--------------------------------------------------------

    private Map<String, Map<String, Integer>> graph;

    public Q2() {
        graph = new HashMap<>();
    }

    public void addNode(String node) {
        graph.putIfAbsent(node, new HashMap<>());
    }

    public void addEdge(String from, String to, int weight) {
        graph.putIfAbsent(from, new HashMap<>());
        graph.putIfAbsent(to, new HashMap<>());
        graph.get(from).put(to, weight); // Directed graph
    }

    public Integer getEdgeWeight(String from, String to) {
        if (graph.containsKey(from) && graph.get(from).containsKey(to)) {
            return graph.get(from).get(to);
        }
        return null;
    }

    public Map<String, Integer> getNeighbors(String node) {
        return graph.getOrDefault(node, new HashMap<>());
    }

    public Map<String, Integer> dijkstraShortestPaths(String startNode, int[][] route, List<Bus> objectBusList) {
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
        Map<String, Integer> distances = new HashMap<>();
        Set<String> visited = new HashSet<>();
        int currentIteration = 0;
    
        // Initialize distances
        for (String node : graph.keySet()) {
            distances.put(node, Integer.MAX_VALUE);
        }
        distances.put(startNode, 0);
    
        pq.offer(new Edge(startNode, startNode, 0));
    
        while (!pq.isEmpty()) {
            Edge current = pq.poll();
    
            if (visited.contains(current.to)) {
                continue;
            }
            visited.add(current.to);
    
            // Update bus locations
            for (int busNo = 0; busNo < objectBusList.size(); busNo++) {
                Bus_Location(busNo, objectBusList, route, currentIteration);
            }
    
            // Update distances for neighbors
            for (Map.Entry<String, Integer> neighbor : graph.get(current.to).entrySet()) {
                String neighborNode = neighbor.getKey();
                int weight = neighbor.getValue();
    
                // Find the bus serving this edge
                Bus servingBus = null;
                for (Bus bus : objectBusList) {
                    if (bus.cur_location == Integer.parseInt(current.to)) {
                        servingBus = bus;
                        break;
                    }
                }
    
                // If no bus is serving this edge, wait for the bus
                int waitTime = 0;
                if (servingBus == null) {
                    waitTime = 1; // Increment wait time for every iteration until bus arrives
                }
    
                int newDist = distances.get(current.to) + weight + waitTime;
    
                if (newDist < distances.get(neighborNode)) {
                    distances.put(neighborNode, newDist);
                    pq.offer(new Edge(current.to, neighborNode, newDist));
                }
            }
    
            currentIteration++; // Increment the iteration count
        }
    
        return distances;
    }
    

    public static void Bus_Location(int bus_no , List<Bus> objetBusList , int route[][] , int cur_iteration){ // bus_no 1 = route 1
        Bus Selected_Bus = objetBusList.get(bus_no); 
        Selected_Bus.cur_location = route[bus_no][cur_iteration];
    }

    public static void printAsChart(int[][] array) {
        for (int[] row : array) {
            for (int element : row) {
                System.out.print((element == 0 ? "-" : element) + "\t");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Q2 graph = new Q2();
        List<Bus> objectBusList = new ArrayList<>(); 
        Scanner scanner = new Scanner(System.in);

        // Input: Number of stations and buses
        int n = scanner.nextInt(); // Number of stations
        int m = scanner.nextInt(); // Number of routes (buses)

        int[][] route = new int[m + 1][n]; // there is no route 0

        // Add each bus station in the graph
        for (int i = 1; i <= n; i++) { // Station numbers are 1 to n
            graph.addNode(String.valueOf(i));
        }

        // Parse the bus schedules and construct edges
        for (int i = 0; i < m; i++) {
            int t = scanner.nextInt(); // Number of stops in the route
            Bus bus = new Bus("Bus"+ (i+1)); // Route_1 = Bus_1
            objectBusList.add(bus);

            // Read the route stops
            for (int j = 0; j < t; j++) {
                route[i + 1][j] = scanner.nextInt();    
            }

            // Add edges for consecutive stops
            for (int j = 0; j < t; j++) {
                int from = route[i + 1][j];
                int to = route[i + 1][(j + 1) % t]; // Wrap around to make it circular
                graph.addEdge(String.valueOf(from), String.valueOf(to), 1);
            }
        }

        // Print the graph for verification
        // System.out.println("Graph representation: " + graph.graph);
        // System.out.println("Route Chart:");
        // printAsChart(route);

        // Compute and print shortest paths from node "1"
        Map<String, Integer> shortestPaths = graph.dijkstraShortestPaths("1", route, objectBusList);
        StringBuilder result = new StringBuilder();
        for (Map.Entry<String, Integer> entry : shortestPaths.entrySet()) {
            if (!entry.getKey().equals("1")) { // Skip Node 1
                int value = entry.getValue() == Integer.MAX_VALUE ? -1 : entry.getValue();
                result.append(value).append(" ");
            }
        }
        System.out.println(result.toString().trim());

        scanner.close();
    }

    static class Edge {
        String from, to;
        int weight;

        Edge(String from, String to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    static class Bus {
        public String bus_name;
        int cur_location;
        Bus(String name){
            bus_name = name;
        }
    }
}