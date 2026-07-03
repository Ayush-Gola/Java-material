package day3;

import java.util.*;
import java.util.stream.*;

class Flight {
    String flightNumber;
    String destination;
    String status;

    public Flight(String flightNumber, String destination, String status) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.status = status;
    }
}

public class OnTimeFlightFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        List<Flight> flights = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" ");
            String flightNumber = parts[0];
            String destination = parts[1];
            String status = parts[2];

            flights.add(new Flight(flightNumber, destination, status));
        }

        String result = flights.stream()
                .filter(flight -> flight.status.equalsIgnoreCase("ON_TIME"))
                .map(flight -> flight.flightNumber)
                .findFirst()
                .orElse("No Flights");

        System.out.println(result);
    }
}
