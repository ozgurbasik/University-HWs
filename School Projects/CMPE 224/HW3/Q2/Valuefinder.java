package HW3.Q2;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Valuefinder {

    public Map<Integer, Map<Integer, Integer>> adjacencyList;

    public void DirectedWeightedGraph() {
        adjacencyList = new HashMap<>();
    }

    public Set<Integer> getVertices() {
        return adjacencyList.keySet();
    }

    public Map<Integer, Integer> getEdges(int vertex) {
        return adjacencyList.get(vertex);
    }

    public void addVertex(int vertex) {
        adjacencyList.putIfAbsent(vertex, new HashMap<>());
    }

    public void addEdge(int vertex1, int vertex2, int weight) {
        addVertex(vertex1);
        addVertex(vertex2);
        adjacencyList.get(vertex1).put(vertex2, weight);
    }

    public void removeEdge(int vertex1, int vertex2) {
        Map<Integer, Integer> map1 = adjacencyList.get(vertex1);
        if (map1 != null) {
            map1.remove(vertex2);
        }
    }

    public void removeVertex(int vertex) {
        Map<Integer, Integer> adjacentVertices = adjacencyList.remove(vertex);
        if (adjacentVertices != null) {
            for (Integer adjacentVertex : adjacentVertices.keySet()) {
                adjacencyList.get(adjacentVertex).remove(vertex);
            }
        }
    }

    public void display() {
        for (Map.Entry<Integer, Map<Integer, Integer>> entry : adjacencyList.entrySet()) {
            for (Map.Entry<Integer, Integer> neighbor : entry.getValue().entrySet()) {
                System.out.println(entry.getKey() + " " + neighbor.getKey() + " " + neighbor.getValue());
            }
        }
    }

    public void createGraph(Valuefinder obj, int[] arr) {
        int a = 0;
        for (int i = 0; i < arr.length / 3; i++) {
            obj.addEdge(arr[a], arr[a + 1], arr[a + 2]);
            a += 3;
        }
    }
}
