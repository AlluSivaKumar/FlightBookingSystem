package FlightBookingSystem;

public class Main
{
    public static void main(String[] args)
    {
        // Using no-argument constructor

        Flight flight1 = new Flight();

        // Using constructor with basic details

        Flight flight2 = new Flight(
                102,
                "6E305",
                "IndiGo"
        );

        // Using constructor with all details

        Flight flight3 = new Flight(
                103,
                "UK810",
                "Vistara",
                "Hyderabad",
                "Mumbai",
                6200,
                100
        );

    }
}
