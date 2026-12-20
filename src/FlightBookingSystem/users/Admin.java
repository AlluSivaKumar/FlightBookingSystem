package FlightBookingSystem.users;

public class Admin extends User {

    public Admin(int userId, String name, String email) {

        super(userId, name, email);

    }

    @Override
    public void performAction() {

        System.out.println("Admin can manage flights and users");

    }

}
