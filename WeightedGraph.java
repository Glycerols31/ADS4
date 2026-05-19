import java.util.*;

public class WeightedGraph<T> {
    private final boolean undirected;
    private final Map<T, Vertex<T>> map = new HashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(T v) {
        if (hasVertex(v))
            return;

        map.put(v, new Vertex<>(v));
    }

    public boolean hasVertex(T v) {
        return map.containsKey(v);
    }

    public Vertex<T> getVertex(T data) {
        return map.get(data);
    }

    public int getVerticesCount() {
        return map.size();
    }

    public void addEdge(T sourceData, T destData, double weight) {
        if (!hasVertex(sourceData))
            addVertex(sourceData);

        if (!hasVertex(destData))
            addVertex(destData);

        if (hasEdge(sourceData, destData)
                || sourceData.equals(destData))
            return; // reject parallels & self-loops

        Vertex<T> source = map.get(sourceData);
        Vertex<T> dest   = map.get(destData);

        source.addAdjacentVertex(dest, weight);

        if (undirected) dest.addAdjacentVertex(source, weight);
    }

    public int getEdgesCount() {
        int count = 0;
        for (Vertex<T> v : map.values()) {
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

    public List<T> adjacencyList(T v) {
        if (!hasVertex(v)) return null;
        Vertex<T> vertex = map.get(v);
        List<T> vertices = new LinkedList<>();
        for (Vertex<T> e : vertex.getAdjacentVertices().keySet()) {
            vertices.add(e.getData());
        }

        return vertices;
    }

    public double getWeight(T sourceData, T destData) {
        if (!hasVertex(sourceData) || !hasVertex(destData))
            throw new RuntimeException("Vertex not found");

        Vertex<T> source = map.get(sourceData);
        Vertex<T> dest   = map.get(destData);
        double w = source.getWeight(dest);

        if (w == Double.MAX_VALUE)
            throw new RuntimeException("No edge between " + sourceData + " and " + destData);

        return w;
    }
}
