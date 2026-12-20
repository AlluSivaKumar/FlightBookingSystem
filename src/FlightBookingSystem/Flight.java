package FlightBookingSystem;

public class Flight
{
    //FLIGHT PROPERTIES

    int flightId;
    String flightNumber;
    String airline;
    String source;
    String destination;
    double price;
    int availableSeats;

    // Parameterized constructor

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
