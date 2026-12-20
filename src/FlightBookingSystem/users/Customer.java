package FlightBookingSystem.users;

public class Customer extends User {

    public Customer(int userId, String name, String email) {

        super(userId, name, email);

    }

    @Override
    public void performAction() {

        System.out.println("Customer can book flights");

    }

}
