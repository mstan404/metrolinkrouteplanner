import java.util.*;

// stores stations and their connections

public class Graph {
    private Map<String, Station> stations = new HashMap <>();
        private Map<Station, List<Connection>> adjList = new HashMap<>();


        public Station getOrCreateStation(String name) {
            stations.putIfAbsent(name, new Station(name));
            return stations.get(name);

        }

    // adds conection between two stations

        public void addConnection(String from, String to, double time) {
            Station s1 = getOrCreateStation(from);
            Station s2 = getOrCreateStation(to);

            adjList.putIfAbsent(s1, new ArrayList<>());
            adjList.get(s1).add(new Connection(s1, s2, time));
        }
    

        public List<Connection> getConnections(Station station) {
            return adjList.getOrDefault(station, new ArrayList<>());
    
        }

        public Station getStation(String name) {
            
            for (String key : stations.keySet()){

                if (key.equalsIgnoreCase(name.trim())) {
                    return stations.get(key);
                }
            }
            return null;
        }
}