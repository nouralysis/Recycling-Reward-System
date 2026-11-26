// CSC231 - Recycling Reward System
// TODO: Implement according to the MS2 UML.

public class RecyclableMaterial {

    private String materialID;
    private double weight;
    private double pointsPerUnit;

    public RecyclableMaterial() {
        this("UNKNOWN", 0.0, 0.0);
    }

    public RecyclableMaterial(String materialID, double weight, double pointsPerUnit) {
        setMaterialID(materialID);
        setWeight(weight);
        setPointsPerUnit(pointsPerUnit);
    }

    public String getMaterialID() {
        return materialID;
    }

    public void setMaterialID(String materialID) {
        if (materialID == null || materialID.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid material ID");
        }
        this.materialID = materialID.trim();
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (weight < 0 || Double.isNaN(weight) || Double.isInfinite(weight)) {
            throw new IllegalArgumentException("Invalid weight");
        }
        this.weight = weight;
    }

    public double getPointsPerUnit() {
        return pointsPerUnit;
    }

    public void setPointsPerUnit(double pointsPerUnit) {
        if (pointsPerUnit < 0 || Double.isNaN(pointsPerUnit)
                || Double.isInfinite(pointsPerUnit)) {
            throw new IllegalArgumentException("Invalid points");
        }
        this.pointsPerUnit = pointsPerUnit;
    }

    public double calculatePoints() {
        return calculatePointsForWeight(weight);
    }

    public double calculatePointsForWeight(double weight) {
        if (weight <= 0 || Double.isNaN(weight) || Double.isInfinite(weight)) {
            return 0.0;
        }
        return weight * pointsPerUnit;
    }

    public double calculatePoints(double bonusPoints) {
        if (bonusPoints < 0) {
            throw new IllegalArgumentException("Invalid bonus");
        }
        return calculatePoints() + bonusPoints;
    }

    public void displayInfo() {
        System.out.println("Material ID: " + materialID);
        System.out.println("Weight: " + weight);
        System.out.println("Points Per Unit: " + pointsPerUnit);
        System.out.println("Calculated Points: " + calculatePoints());
    }
}
