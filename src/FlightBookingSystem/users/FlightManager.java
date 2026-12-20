package FlightBookingSystem.users;

public class FlightManager extends User {

    public FlightManager(int userId, String name, String email) {

        super(userId, name, email);

    }

    public void updateFlightSchedule() {

        System.out.println("Flight Manager can update schedules.");

    }

}
