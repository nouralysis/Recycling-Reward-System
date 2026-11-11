
public class User {

    // Attributes
    private int userId;
    private String name;
    private String email;
    private String password;
    protected String role;

    // Default constructor
    public User() {
        role = "User";
    }

    // Parameterized constructor
    public User(int userId, String name, String email, String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = "User";
    }

    // Login method
    public boolean login(String email, String password) {
        return this.email != null
                && this.password != null
                && this.email.equals(email)
                && this.password.equals(password);
    }

    // Logout method
    public void logout() {
        System.out.println(name + " logged out.");
    }

    // Update profile
    public boolean updateProfile(String name, String email) {
        if (name == null || name.trim().isEmpty()
                || !validateEmail(email)) {
            return false;
        }

        this.name = name;
        this.email = email;
        return true;
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    // Email validation
    public boolean validateEmail(String email) {
        return email != null
                && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
}
