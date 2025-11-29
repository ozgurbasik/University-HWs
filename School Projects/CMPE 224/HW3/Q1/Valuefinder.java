package HW3.Q1;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Valuefinder {

    public Map<Integer, Map<Integer, Integer>> adjacencyList;

    public void UndirectedWeightedGraph() {
        adjacencyList = new HashMap<>();
    }

    public Set<Integer> getVertices() {
        return adjacencyList.keySet();
    }

    // Get edges connected to a vertex
    public Map<Integer, Integer> getEdges(int vertex) {
        return adjacencyList.get(vertex);
    }
    
    // Add a vertex to the graph
    public void addVertex(int vertex) {
        adjacencyList.putIfAbsent(vertex, new HashMap<>());
    }

    // Add an edge with weight to the graph
    public void addEdge(int vertex1, int vertex2, int weight) {
        addVertex(vertex1);
        addVertex(vertex2);
        adjacencyList.get(vertex1).put(vertex2, weight);
        adjacencyList.get(vertex2).put(vertex1, weight); // Since the graph is undirected
    }

    // Remove an edge from the graph
    public void removeEdge(int vertex1, int vertex2) {
        Map<Integer, Integer> map1 = adjacencyList.get(vertex1);
        Map<Integer, Integer> map2 = adjacencyList.get(vertex2);
        if (map1 != null) {
            map1.remove(vertex2);
        }
        if (map2 != null) {
            map2.remove(vertex1);
        }
    }

    // Remove a vertex from the graph
    public void removeVertex(int vertex) {
        Map<Integer, Integer> adjacentVertices = adjacencyList.remove(vertex);
        if (adjacentVertices != null) {
            for (Integer adjacentVertex : adjacentVertices.keySet()) {
                adjacencyList.get(adjacentVertex).remove(vertex);
            }
        }
    }

    // Display the graph
    public void display() {
        for (Map.Entry<Integer, Map<Integer, Integer>> entry : adjacencyList.entrySet()) {
            for (Map.Entry<Integer, Integer> neighbor : entry.getValue().entrySet()) {
                System.out.println(entry.getKey() +" " + neighbor.getKey() + " " + neighbor.getValue());
            }
        }
    }

    // Create the graph from an array
    public void createGraph(Valuefinder obj, int[] arr) {
        int a = 0;
        for(int i = 0; i < arr.length / 3; i++){
            obj.addEdge(arr[a], arr[a+1], arr[a+2]);
            a+=3;
        }
    }

    public static void main(String args[]){
        Valuefinder graph = new Valuefinder();
        graph.UndirectedWeightedGraph();
        graph.createGraph(graph, FileRead.readFile("Java\\School Projects\\CMPE 224\\HW3\\Q1\\HW3_Q1.txt"));
        graph.display();
    }
}