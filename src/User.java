
public class User extends Person {

    // Attributes
    private int userId;
    private String password;
    protected String role;

    // Default constructor
    public User() {
        super();
        role = "User";
    }

    // Parameterized constructor
    public User(int userId, String name, String email, String password) {
        super(name, email);
        this.userId = userId;
        this.password = password;
        this.role = "User";
    }

    // Login method
    public boolean login(String email, String password) {
        return getEmail() != null
                && this.password != null
                && getEmail().equals(email)
                && this.password.equals(password);
    }

    // Logout method
    public void logout() {
        System.out.println(getName() + " logged out.");
    }

    // Update profile
    public boolean updateProfile(String name, String email) {
        if (name == null || name.trim().isEmpty()
                || !validateEmail(email)) {
            return false;
        }

        setName(name);
        setEmail(email);
        return true;
    }

    // Getters
    public int getUserId() {
        return userId;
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
