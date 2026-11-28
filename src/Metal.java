
// CSC231 - Recycling Reward System

public class Metal extends RecyclableMaterial {

    private String metalType;
    private String recyclingCategory;

    // Default constructor
    public Metal() {
        this("METAL-UNKNOWN", 0.0, 0.0,
             "Unspecified", "Metal");
    }

    // Parameterized constructor
    public Metal(String materialID, double weight,
                 double pointsPerUnit, String metalType,
                 String recyclingCategory) {

        super(materialID, weight, pointsPerUnit);
        setMetalType(metalType);
        setRecyclingCategory(recyclingCategory);
    }

    // Getters
    public String getMetalType() {
        return metalType;
    }

    public String getRecyclingCategory() {
        return recyclingCategory;
    }

    // Setters
    public void setMetalType(String metalType) {
        if (metalType == null || metalType.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Metal type cannot be empty.");
        }

        this.metalType = metalType.trim();
    }

    public void setRecyclingCategory(String recyclingCategory) {
        if (recyclingCategory == null ||
                recyclingCategory.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Recycling category cannot be empty.");
        }

        this.recyclingCategory = recyclingCategory.trim();
    }

    // Calculate points
    @Override
    public double calculatePoints() {
        return calculatePointsForWeight(getWeight());
    }

    // Display information
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Metal Type: " + metalType);
        System.out.println("Recycling Category: "
                           + recyclingCategory);
    }
}
