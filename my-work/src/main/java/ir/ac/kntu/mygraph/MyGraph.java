package ir.ac.kntu.mygraph;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class MyGraph {
    Node[] graph;
    int time;

    public MyGraph(int n) {
        graph = new Node[n];
    }

    public void addEdge(int origin, int destination, int weight) {
        Node newNode = new Node(destination, weight);
        newNode.next = graph[origin];
        graph[origin] = newNode;
    }

    public void addUndirectedEdge(int u, int v, int w) {
        addEdge(u, v, w);
        addEdge(v, u, w);
    }

    enum Color {
        WHITE, GRAY, BLACK
    }

    public int[] bfs(int start) {
        int n = graph.length;
        Color[] color = new Color[n];
        int[] distance = new int[n];

        Arrays.fill(color, Color.WHITE);
        Arrays.fill(distance, -1);

        Queue<Integer> queue = new LinkedList<>();

        color[start] = Color.GRAY;
        distance[start] = 0;
        queue.add(start);

        while (!queue.isEmpty()) {
            int u = queue.poll();

            Node current = graph[u];
            while (current != null) {
                int v = current.destination;
                if (color[v] == Color.WHITE) {
                    color[v] = Color.GRAY;
                    distance[v] = distance[u] + 1;
                    queue.add(v);
                }
                current = current.next;
            }

            color[u] = Color.BLACK;
        }

        return distance;
    }

    public DFSResult dfs(int start) {
        int n = graph.length;

        Color[] color = new Color[n];
        int[] parent = new int[n];
        int[] disc = new int[n];
        int[] fin = new int[n];

        Arrays.fill(color, Color.WHITE);
        Arrays.fill(parent, -1);
        Arrays.fill(disc, -1);
        Arrays.fill(fin, -1);

        time = 0;

        dfsVisit(start, color, parent, disc, fin);

        return new DFSResult(parent, disc, fin);
    }

    private void dfsVisit(int u, Color[] color, int[] parent, int[] disc, int[] fin) {
        color[u] = Color.GRAY;
        disc[u] = ++time;

        Node current = graph[u];
        while (current != null) {
            int v = current.destination;
            if (color[v] == Color.WHITE) {
                parent[v] = u;
                dfsVisit(v, color, parent, disc, fin);
            }
            current = current.next;
        }

        color[u] = Color.BLACK;
        fin[u] = ++time;
    }

    public void printGraph() {
        for (int i = 0; i < graph.length; i++) {
            System.out.print(i + " -> ");
            Node current = graph[i];
            while (current != null) {
                System.out.print(current + " -> ");
                current = current.next;
            }
            System.out.println("null");
        }
    }

    record DFSResult(int[] parent, int[] discoveryTime, int[] finishingTime) {}

}

class Node {

    int destination;
    int weight;
    Node next;

    public Node(int destination, int weight) {
        this.destination = destination;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "(" + destination + ", weight=" + weight + ")";
    }

}
