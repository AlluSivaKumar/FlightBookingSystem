package FlightBookingSystem;

public class Flight {
    private int flightId;
    private String flightNumber;
    private String airline;
    private String source;
    private String destination;
    private double price;
    private int availableSeats;

    // Parameterized Constructor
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

    // Getters
    public int getFlightId() {
        return flightId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getAirline() {
        return airline;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    // Setters
    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Invalid ticket price!");
        }
    }

    public void setAvailableSeats(int availableSeats) {
        if (availableSeats >= 0) {
            this.availableSeats = availableSeats;
        } else {
            System.out.println("Invalid seat count!");
        }
    }
}
