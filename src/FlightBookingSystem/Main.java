package FlightBookingSystem;

import FlightBookingSystem.users.*;

public class Main {

    public static void main(String[] args) {

        // Customer object

        Customer customer = new Customer(
                101,
                "Siva",
                "siva@gmail.com"
        );

        System.out.println("CUSTOMER DETAILS");

        customer.displayUserDetails();
        customer.bookFlight();

        System.out.println("--------------------");

        // Admin object

        Admin admin = new Admin(
                102,
                "Ramesh",
                "admin@gmail.com"
        );

        System.out.println("ADMIN DETAILS");

        admin.displayUserDetails();
        admin.manageFlights();
        admin.manageUsers();

        System.out.println("--------------------");

        // Flight Manager object

        FlightManager manager = new FlightManager(
                103,
                "Kiran",
                "manager@gmail.com"
        );

        System.out.println("FLIGHT MANAGER DETAILS");

        manager.displayUserDetails();
        manager.updateFlightSchedule();

        System.out.println("--------------------");

        // Support Agent object

        SupportAgent agent = new SupportAgent(
                104,
                "Rahul",
                "support@gmail.com"
        );

        System.out.println("SUPPORT AGENT DETAILS");

        agent.displayUserDetails();
        agent.handleCustomerQueries();

    }

}
