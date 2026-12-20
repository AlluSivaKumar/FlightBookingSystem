package FlightBookingSystem;

public class Flight
{
    int flightId;
    String flightNumber;
    String airline;
    String source;
    String destination;
    double price;
    int availableSeats;

    // Constructor 1: No arguments

    public Flight() {

        System.out.println("Flight created");

    }

    // Constructor 2: Basic details

    public Flight(int flightId, String flightNumber,
                  String airline) {

        this.flightId = flightId;
        this.flightNumber = flightNumber;
        this.airline = airline;

    }

    // Constructor 3: All details

    public Flight(int flightId,
                  String flightNumber,
                  String airline,
                  String source,
                  String destination,
                  double price,
                  int availableSeats) {

        this.flightId = flightId;
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.source = source;
        this.destination = destination;
        this.price = price;
        this.availableSeats = availableSeats;

    }
}
