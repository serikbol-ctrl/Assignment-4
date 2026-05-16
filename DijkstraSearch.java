import java.util.*;

public class DijkstraSearch<V> {

    public Map<Vertex<V>, Double> dijkstra(Vertex<V> start) {

        Map<Vertex<V>, Double> distances = new HashMap<>();
        PriorityQueue<Vertex<V>> pq =
                new PriorityQueue<>(Comparator.comparingDouble(distances::get));

        distances.put(start, 0.0);
        pq.add(start);

        while (!pq.isEmpty()) {
            Vertex<V> current = pq.poll();

            for (Map.Entry<Vertex<V>, Double> entry :
                    current.getAdjacentVertices().entrySet()) {

                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();

                double newDist =
                        distances.get(current) + weight;

                if (!distances.containsKey(neighbor)
                        || newDist < distances.get(neighbor)) {

                    distances.put(neighbor, newDist);
                    pq.add(neighbor);
                }
            }
        }

        return distances;
    }
}