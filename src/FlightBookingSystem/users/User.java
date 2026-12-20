
package FlightBookingSystem.users;

public class User {

    private int userId;
    private String name;
    private String email;

    public User(int userId, String name, String email) {

        this.userId = userId;
        this.name = name;
        this.email = email;

    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void displayUserDetails() {

        System.out.println("User ID: " + userId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);

    }

    // Common parent method

    public void performAction() {

        System.out.println("User performing an action");

    }

}
