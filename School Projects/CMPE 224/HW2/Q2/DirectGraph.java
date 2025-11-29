import java.util.LinkedList;

public class DirectGraph {
    private int V;
    private LinkedList<Integer>[] adjList;

    public DirectGraph(int V) {
        this.V = V;
        adjList = new LinkedList[V];
        for (int i = 0; i < V; ++i) {
            adjList[i] = new LinkedList<>();
        }
    }

    public void addEdge(int src, int dest) {
        adjList[src].add(dest);
    }

    public LinkedList<Integer> getAdjacentVertices(int v) {
        return adjList[v];
    }

    public int getVertexCount() {
        return V;
    }
}
