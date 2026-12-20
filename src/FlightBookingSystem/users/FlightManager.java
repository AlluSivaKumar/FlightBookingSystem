
package FlightBookingSystem.users;

public class FlightManager extends User {

    public FlightManager(int userId, String name, String email) {

        super(userId, name, email);

    }

    @Override
    public void performAction() {

        System.out.println("Flight Manager can update flight schedules");

    }

}
