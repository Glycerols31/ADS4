import java.util.*;

public class UnweightedGraph<T> {
    private final boolean undirected;
    private final Map<T, Vertex<T>> map = new HashMap<>();

    public UnweightedGraph() {
        this(true);
    }

    public UnweightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(T data) {
        if (hasVertex(data))
            return;

        map.put(data, new Vertex<>(data));
    }

    public int getVerticesCount() {
        return map.size();
    }

    public boolean hasVertex(T data) {
        return map.containsKey(data);
    }

    public Vertex<T> getVertex(T data) {
        return map.get(data);
    }

    public void addEdge(T sourceData, T destData) {
        if (!hasVertex(sourceData))
            addVertex(sourceData);

        if (!hasVertex(destData))
            addVertex(destData);

        Vertex<T> source = map.get(sourceData);
        Vertex<T> dest   = map.get(destData);

        if (hasEdge(sourceData, destData)
                || sourceData.equals(destData))
            return; // reject parallels & self-loops

        source.addAdjacentVertex(dest);

        if (undirected) dest.addAdjacentVertex(source);
    }

    public int getEdgesCount() {
        int count = 0;
        for (Vertex<T> v: map.values()) {
            count += v.getAdjacentVertices().size();
        }

        if (undirected)
            count /= 2;

        return count;
    }

    public boolean hasEdge(T sourceData, T destData) {
        if (!hasVertex(sourceData)) return false;
        Vertex<T> source = map.get(sourceData);
        Vertex<T> dest   = map.get(destData);
        return source.contains(dest);
    }

    public List<T> adjacencyList(T data) {
        if (!hasVertex(data)) return null;
        Vertex<T> vertex = map.get(data);
        List<T> neighbours = new LinkedList<>();
        for (Vertex<T> neighbour : vertex.getAdjacentVertices().keySet()) {
            neighbours.add(neighbour.getData());
        }
        return neighbours;
    }
}

