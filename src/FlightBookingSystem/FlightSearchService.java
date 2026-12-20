package FlightBookingSystem;

public class FlightSearchService {

    // Method 1

    public void searchFlights(String source,
                              String destination) {

        System.out.println(
                "Searching flights from " + source +
                        " to " + destination
        );

    }

    // Method 2

    public void searchFlights(String source,
                              String destination,
                              String date) {

        System.out.println(
                "Searching flights from " + source +
                        " to " + destination +
                        " on " + date
        );

    }

    // Method 3

    public void searchFlights(String source,
                              String destination,
                              int passengers) {

        System.out.println(
                "Searching flights from " + source +
                        " to " + destination +
                        " for " + passengers + " passengers"
        );

    }

}
