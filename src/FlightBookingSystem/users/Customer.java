
package FlightBookingSystem.users;

public class Customer extends User {

    public Customer(int userId, String name, String email) {

        super(userId, name, email);

    }

    public void bookFlight() {

        System.out.println("Customer can book flights.");

    }

}
