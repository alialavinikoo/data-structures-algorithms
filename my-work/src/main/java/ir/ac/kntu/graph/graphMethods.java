package ir.ac.kntu.graph;

import java.util.*;

public class graphMethods {

    public static void main(String[] args) {
        graphMethods methods = new graphMethods();
        Graph<Integer> graph = methods.makeGraph();
    }

    private Graph<Integer> makeGraph() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter nodes and edges number");

        int n = scanner.nextInt();
        int m = scanner.nextInt();

        Graph<Integer> graph = new Graph<>();

        System.out.println("enter edges");
        for (int i = 0; i < n; i++) {
            graph.addNode(new Node(i));
        }
        for (int i = 0; i < m; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            graph.getNode(a).addNeighbor(graph.getNode(b));
            graph.getNode(b).addNeighbor(graph.getNode(a));
        }
        scanner.close();
        return graph;
    }

    private void bfs(Node<Integer> start) {
        Queue<Node<Integer>> queue = new LinkedList<>();
        List<Node<Integer>> visited = new ArrayList<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            Node<Integer> cur = queue.poll();
            System.out.println(cur.getValue());

            for (Node<Integer> neighbor : cur.getNeighbors()) {
                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                    visited.add(neighbor);
                }
            }
        }
    }

    private void dfs(Node<Integer> start, List<Node<Integer>> visited) {

        visited.add(start);
        System.out.println(start.getValue());

        for (Node<Integer> neighbor : start.getNeighbors()) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited);
            }
        }
    }

    private void printMatrix(List<Node<Integer>> subgraph, int totalNodes) {
        int[][] matrix = new int[totalNodes][totalNodes];

        for (Node<Integer> node : subgraph) {
            for (Node<Integer> neighbor : node.getNeighbors()) {
                matrix[node.getValue()][neighbor.getValue()] = 1;
            }
        }

        System.out.println("Subgraph Adjacency Matrix:");
        for (int i = 0; i < totalNodes; i++) {
            for (int j = 0; j < totalNodes; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

}
