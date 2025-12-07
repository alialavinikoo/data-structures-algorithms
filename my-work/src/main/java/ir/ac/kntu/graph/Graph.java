package ir.ac.kntu.graph;

import java.util.ArrayList;
import java.util.List;

public class Graph<T extends Object> {
    private List<Node<T>> nodes;

    public Graph() {
        this.nodes = new ArrayList<>();
    }

    public void addNode(Node node) {
        nodes.add(node);
    }

    public Node<T> getNode(T value) {
        for (Node node : nodes) {
            if (node.getValue().equals(value)) {
                return node;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Graph{" +
                "nodes=" + nodes +
                '}';
    }

    public List<Node<T>> getNodes() {
        return nodes;
    }
}

class Node<T extends Object> {
    private T value;
    private List<Node> neighbors;

    public Node(T value) {
        this.value = value;
        this.neighbors = new ArrayList<>();
    }

    public T getValue() {
        return value;
    }

    public List<Node> getNeighbors() {
        return neighbors;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public void addNeighbor(Node node) {
        neighbors.add(node);
    }

    @Override
    public String toString() {
        return value + ": " + neighbors;
    }
}

