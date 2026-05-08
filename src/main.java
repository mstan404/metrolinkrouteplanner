import java.io.*;
import java.util.*;



public class Main {
    public static void main(String[] args) {

        // creates graph objects and stores the stations and connections
        Graph graph = new Graph();

        // reads the stations and route data from the csv file
        try (BufferedReader br = new BufferedReader(new FileReader("Metrolink_times_linecolour.csv"))) {

            String line;
           boolean firstLine = true;

// loops through eachh row in the csv file

while ((line = br.readLine()) != null) {

// skips header row in csv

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

        String startName = "";
String endName = "";

Station start = null;
Station end = null;

// repeats until user enters valid station
while (start == null) {

    System.out.print("Enter start station: ");
    startName = scanner.nextLine();

    start = graph.getStation(startName);

    if (start == null) {
        System.out.println("Invalid start station. Please try again.");
    }
}

// repeeats everything until the user enters a valid station
while (end == null) {

    System.out.print("Enter destination station: ");
    endName = scanner.nextLine();

    end = graph.getStation(endName);

    if (end == null) {
        System.out.println("Invalid destination station. Please try again.");
    }
}



        List<Station> route = RouteFinder.findRoute(graph, start, end);


        System.out.println("Route:");
        for (Station s : route) {
            System.out.println(s.getName());
        }
    }

}