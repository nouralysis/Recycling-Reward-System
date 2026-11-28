public class Person {

    // Shared personal attributes
    private String name;
    private String email;

    // Default constructor
    public Person() {
    }

    // Parameterized constructor
    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    protected void setName(String name) {
        this.name = name;
    }

    protected void setEmail(String email) {
        this.email = email;
    }
}
