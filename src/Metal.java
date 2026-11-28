// CSC231 - Recycling Reward System

public class Metal extends RecyclableMaterial {

    private String metalType;
    private String recyclingCategory;

    // Default constructor
    public Metal() {
        super();
        metalType = "";
        recyclingCategory = "";
    }

    // Parameterized constructor
    public Metal(String materialID, double weight,
                 double pointsPerUnit, String metalType,
                 String recyclingCategory) {

        super(materialID, weight, pointsPerUnit);
        this.metalType = metalType;
        this.recyclingCategory = recyclingCategory;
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
        this.metalType = metalType;
    }

    public void setRecyclingCategory(String recyclingCategory) {
        this.recyclingCategory = recyclingCategory;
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
