import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Vertex<T> {
    private T data;
    private Map<Vertex<T>, Double> adjacentVertices;

    // getters&setters constructors
    public Vertex() {
        this.adjacentVertices = new HashMap<>();
    }

    public Vertex(T data) {
        this.data = data;
        this.adjacentVertices = new HashMap<>();
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Map<Vertex<T>, Double> getAdjacentVertices() {
        return adjacentVertices;
    }

    public double getWeight(Vertex<T> destination) {
        return adjacentVertices.getOrDefault(destination, Double.MAX_VALUE);
    }

    // equals
    public boolean equals(Object o){
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()){
            return false;
        }
        Vertex<?> vertex = (Vertex<?>) o;
        return Objects.equals(data, vertex.data);
    }

    public int hashCode(){
        return Objects.hash(data);
    }

    public void addAdjacentVertex(Vertex<T> destination, double weight) {
        adjacentVertices.put(destination, weight);
    }

    public void addAdjacentVertex(Vertex<T> destination) {
        adjacentVertices.put(destination, 1.0);
    }

    public String toString() {
        return "Vertex(" + data + ")";
    }

    public boolean contains(Vertex<T> vertex){
        return adjacentVertices.containsKey(vertex);
    }
}
