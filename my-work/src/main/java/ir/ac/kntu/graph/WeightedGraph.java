package ir.ac.kntu.graph;

import java.util.ArrayList;
import java.util.List;

public class WeightedGraph<T extends Object> {
    List<Vertex<T>> vertexList = new ArrayList<>();
}
class Vertex<T extends Object> {

    private final T data;
    private boolean visited;
    private List<Neighbor<T>> neighbors = new ArrayList<>();

    public Vertex(T data) {
        visited = false;
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public boolean isVisited() {
        return visited;
    }

    public void setVisited(boolean visited) {
        this.visited = visited;
    }

    public List<Neighbor<T>> getNeighbors() {
        return neighbors;
    }

    public void setNeighbors(List<Neighbor<T>> neighbors) {
        this.neighbors = neighbors;
    }

    public void addNeighbor(Neighbor<T> neighbor) {
        neighbors.add(neighbor);
    }
}

class Neighbor<T extends Object> {
    private final Vertex<T> vertex;
    private final Edge edge;

    public Neighbor(Vertex<T> vertex, Edge edge) {
        this.vertex = vertex;
        this.edge = edge;
    }

    public Vertex<T> getVertex() {
        return vertex;
    }

    public Edge getEdge() {
        return edge;
    }
}

class Edge {
    private final long weight;
    private boolean included;

    public Edge(long weight) {
        included = false;
        this.weight = weight;
    }

    public long getWeight() {
        return weight;
    }

    public boolean isIncluded() {
        return included;
    }

    public void setIncluded(boolean included) {
        this.included = included;
    }
}
