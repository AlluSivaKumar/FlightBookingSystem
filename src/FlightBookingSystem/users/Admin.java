
package FlightBookingSystem.users;

public class Admin extends User {

    public Admin(int userId, String name, String email) {

        super(userId, name, email);

    }

    public void manageFlights() {

        System.out.println("Admin can manage all flights.");

    }

    public void manageUsers() {

        System.out.println("Admin can manage users.");

    }

}
