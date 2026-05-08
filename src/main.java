import java.io.*;
import java.util.*;



public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        
        try (BufferedReader br = new BufferedReader(new FileReader("Metrolink_times_linecolour.csv"))) {

            String line;
           boolean firstLine = true;

while ((line = br.readLine()) != null) {

    if (firstLine) {
        firstLine = false;
        continue;
    }

    String[] parts = line.split(",");

    if (parts.length < 3) continue;

    String from = parts[0].trim();
    String to = parts[1].trim();
    double time = Double.parseDouble(parts[2].trim());

    graph.addConnection(from, to, time);
    graph.addConnection(to, from, time);
}




        } catch (Exception e) {
            e.printStackTrace();
        }

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter start station: ");
        String startName = scanner.nextLine();

        System.out.print("Enter end station: ");
        String endName = scanner.nextLine();


        Station start = graph.getStation(startName);
        Station end = graph.getStation(endName);

        if (start == null || end == null) {
            System.out.println("Invalid station.");
            return;
        }



        List<Station> route = RouteFinder.findRoute(graph, start, end);


        System.out.println("Route:");
        for (Station s : route) {
            System.out.println(s.getName());
        }
    }

}