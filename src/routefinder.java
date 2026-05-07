import java.util.*;



public class RouteFinder {

    public static List<Station> findRoute(Graph graph, Station start, Station end) {
        Queue<Station> queue = new LinkedList<>();
        Map<Station, Station> prev = new HashMap<>();
        Set<Station> visited = new HashSet<>();

        
        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            Station current = queue.poll();


            if (current.equals(end)) break;

            for (Connection c : graph.getConnections(current)) {
                Station next = c.getTo();


                if (!visited.contains(next)) {
                    visited.add(next);
                    prev.put(next, current);
                    queue.add(next);
                }
            }
        }

        List<Station> path = new ArrayList<>();
        for (Station at = end; at != null; at = prev.get(at)) {
            path.add(at);

        }

        Collections.reverse(path);
        return path;
    }
}