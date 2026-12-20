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

        System.out.println(flight1.flightNumber);
        System.out.println(flight1.airline);
        System.out.println(flight1.source);
        System.out.println(flight1.destination);
    }
}
