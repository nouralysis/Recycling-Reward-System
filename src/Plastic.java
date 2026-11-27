// CSC231 - Recycling Reward System
// Member 5 - Plastic class

// Plastic inherits the common properties and methods of the RecyclableMaterial superclass.
public class Plastic extends RecyclableMaterial {

    // Private attributes specific to plastic materials
    private String plasticType;
    private String recyclingCategory;

    // Default constructor: creates a Plastic object with predefined initial values.
    public Plastic() {
        this("PLASTIC-UNKNOWN", 0.0, 0.0,
             "Unspecified", "Plastic");
    }

    // Parameterized constructor: creates a Plastic object using values provided by the user.
    public Plastic(String materialID, double weight,
                   double pointsPerUnit, String plasticType,
                   String recyclingCategory) {

        // Call the superclass constructor to initialize the material ID, weight and points per unit.
        super(materialID, weight, pointsPerUnit);

        // Use setters to validate and initialize the attributes specific to Plastic.
        setPlasticType(plasticType);
        setRecyclingCategory(recyclingCategory);
    }

    // Getters: allow other classes to read private attributes.

    // Return the type of plastic.
    public String getPlasticType() {
        return plasticType;
    }

    // Return the recycling category of the plastic.
    public String getRecyclingCategory() {
        return recyclingCategory;
    }

    // Setters: update private attributes after validation.

    public void setPlasticType(String plasticType) {

        // Reject null, empty or whitespace-only values.
        // Throw an exception if the input is invalid.
        if (plasticType == null || plasticType.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid plastic type");
        }

        // Use "this" to distinguish the instance variable from the parameter with the same name.
        // trim() removes leading and trailing spaces.
        this.plasticType = plasticType.trim();
    }

    public void setRecyclingCategory(String recyclingCategory) {

        // Validate the recycling category before updating it.
        if (recyclingCategory == null ||
            recyclingCategory.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid recycling category");
        }

        // Update the attribute only if the input is valid.
        this.recyclingCategory = recyclingCategory.trim();
    }
    // Method overriding: redefine the inherited calculatePoints() method in the Plastic subclass.
    @Override
    public double calculatePoints() {
        // Retrieve the weight using the inherited getter.
        // Calculate points using the superclass method.
        // Formula: weight * pointsPerUnit.
        return calculatePointsForWeight(getWeight());
    }

    // Method overriding: display both inherited information and Plastic-specific information.
    @Override
    public void displayInfo() {

        // Display the common material information by calling the superclass method.
        super.displayInfo();

        // Display the additional Plastic attributes.
        System.out.println("Plastic Type: " + plasticType);
        System.out.println("Recycling Category: " + recyclingCategory);
    }
}

