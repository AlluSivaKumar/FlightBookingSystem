package FlightBookingSystem.users;

public class SupportAgent extends User {

    public SupportAgent(int userId, String name, String email) {

        super(userId, name, email);

    }

    public void handleCustomerQueries() {

        System.out.println("Support Agent handles customer queries.");

    }

}
