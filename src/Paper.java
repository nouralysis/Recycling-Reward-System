// CSC231 - Recycling Reward System
// TODO: Implement according to the MS2 UML.

public class Paper extends RecyclableMaterial {

    private String paperType;
    private String recyclingCategory;

    public Paper() {
        this("PAPER-UNKNOWN", 0.0, 0.0, "Unspecified", "Paper");
    }

    public Paper(String materialID, double weight, double pointsPerUnit,
                 String paperType, String recyclingCategory) {

        super(materialID, weight, pointsPerUnit);
        setPaperType(paperType);
        setRecyclingCategory(recyclingCategory);
    }

    public String getPaperType() {
        return paperType;
    }

    public void setPaperType(String paperType) {
        if (paperType == null || paperType.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid paper type");
        }
        this.paperType = paperType.trim();
    }

    public String getRecyclingCategory() {
        return recyclingCategory;
    }

    public void setRecyclingCategory(String recyclingCategory) {
        if (recyclingCategory == null || recyclingCategory.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid category");
        }
        this.recyclingCategory = recyclingCategory.trim();
    }

    @Override
    public double calculatePoints() {
        return calculatePointsForWeight(getWeight());
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Paper Type: " + paperType);
        System.out.println("Recycling Category: " + recyclingCategory);
    }
}
