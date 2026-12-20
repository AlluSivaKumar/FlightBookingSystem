package FlightBookingSystem;

public class Main
{
    public static void main(String[] args)
    {
        Flight flight1 = new Flight(
                101,
                "AI202",
                "Air India",
                "Hyderabad",
                "Delhi",
                5500,
                120
        );

        // Getting flight details

        System.out.println("Flight ID: "
                + flight1.getFlightId());

        System.out.println("Flight Number: "
                + flight1.getFlightNumber());

        System.out.println("Airline: "
                + flight1.getAirline());

        System.out.println("Price: "
                + flight1.getPrice());

        // Updating ticket price

        flight1.setPrice(6000);

        System.out.println("Updated Price: "
                + flight1.getPrice());

        // Invalid price

        flight1.setPrice(-500);

        System.out.println("Final Price: "
                + flight1.getPrice());
    }
}
