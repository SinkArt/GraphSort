import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Graph {

    private final Map<Integer, Set<Integer>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }
    public void addVertex(int vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            adjacencyList.put(vertex, new HashSet<>());
        }
    }
    public boolean addEdge(int source, int destination) {
        addVertex(source);
        addVertex(destination);
        boolean addedToSource = adjacencyList.get(source).add(destination);
        adjacencyList.get(destination).add(source);
        return addedToSource;
    }
    public boolean removeVertex(int vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            return false;
        }
        for (Set<Integer> neighbors : adjacencyList.values()) {
            neighbors.remove(vertex);
        }
        adjacencyList.remove(vertex);
        return true;
    }
    public boolean removeEdge(int source, int destination) {
        if (!hasVertex(source) || !hasVertex(destination)) {
            return false;
        }
        boolean removedFromSource = adjacencyList.get(source).remove(destination);
        adjacencyList.get(destination).remove(source);
        return removedFromSource;
    }
    public boolean hasVertex(int vertex) {
        return adjacencyList.containsKey(vertex);
    }
    public boolean hasEdge(int source, int destination) {
        return hasVertex(source) && adjacencyList.get(source).contains(destination);
    }

}