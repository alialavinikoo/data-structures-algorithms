package ir.ac.kntu.graph;

import java.util.*;

public class WeightedGraphMethods {

    private List<Vertex<Integer>> makeGraph() {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int m = scanner.nextInt();

        List<Vertex<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new Vertex<>(i));
        }
        for (int i = 0; i < m; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            long weight = scanner.nextLong();
            graph.get(a - 1).addNeighbor(new Neighbor<>(graph.get(b - 1), new Edge(weight)));
            graph.get(b - 1).addNeighbor(new Neighbor<>(graph.get(a - 1), new Edge(weight)));
        }
        scanner.close();
        return graph;
    }

    private static int prim(List<Vertex<Integer>> graph) {
        graph.get(0).setVisited(true);

        int min = 0;
        while (graph.stream().anyMatch(v -> !v.isVisited())) {
            Neighbor<Integer> theNeighbor = graph.stream().filter(Vertex::isVisited)
                    .map(Vertex::getNeighbors)
                    .flatMap(Collection::stream)
                    .filter(neighbor -> !neighbor.getVertex().isVisited())
                    .min(Comparator.comparingLong(neighbor -> neighbor.getEdge().getWeight()))
                    .get();

            theNeighbor.getVertex().setVisited(true);
            theNeighbor.getEdge().setIncluded(true);
            min += theNeighbor.getEdge().getWeight();
        }

        return min;
    }
}
