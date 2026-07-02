public class User {

    // Instance variables
    private int userId;
    private String userName;

    // Constructor
    public User(int userId, String userName) {
        this.userId = userId;
        this.userName = userName;
    }

    // Getter methods
    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    // Display user details
    public void displayUser() {
        System.out.println("User ID   : " + userId);
        System.out.println("User Name : " + userName);
    }
}