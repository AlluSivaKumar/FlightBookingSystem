package FlightBookingSystem;

import FlightBookingSystem.users.*;

public class Main {

    public static void main(String[] args) {

        User user1 = new Customer(
                101, "Siva", "siva@gmail.com"
        );

        User user2 = new Admin(
                102, "Ramesh", "admin@gmail.com"
        );

        User user3 = new FlightManager(
                103, "Kiran", "manager@gmail.com"
        );

        user1.performAction();

        user2.performAction();

        user3.performAction();

    }

}
