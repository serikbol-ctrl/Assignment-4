import java.util.HashSet;
import java.util.Set;

public abstract class Search<V> {
    protected Set<Vertex<V>> visited = new HashSet<>();

    public abstract void search(Vertex<V> start);
}