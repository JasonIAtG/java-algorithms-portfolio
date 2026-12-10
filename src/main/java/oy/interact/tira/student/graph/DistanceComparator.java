package oy.interact.tira.student.graph;

import java.util.Comparator;
import java.util.Map;

public class DistanceComparator<T> implements Comparator<Vertex<T>> {
    private final Graph<T> graph;
    private final Map<Vertex<T>, Visit<T>> paths;

    public DistanceComparator(Graph<T> graph, Map<Vertex<T>, Visit<T>> paths) {
        this.graph = graph;
        this.paths = paths;
    }

    @Override
    public int compare(Vertex<T> lhs, Vertex<T> rhs) {
        double lhsDistance = graph.distance(lhs, paths);
        double rhsDistance = graph.distance(rhs, paths);

        // Return -1 if lhs < rhs, 1 if lhs > rhs, and 0 if they are equal.
        return Double.compare(lhsDistance, rhsDistance);
    }

}
