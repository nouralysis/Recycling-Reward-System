public class RecyclingRecord {

    // Attributes
    private int recordId;
    private Recycler recycler;
    private RecyclableMaterial material;
    private double weightKg;
    private int earnedPoints;
    private String status;
    private boolean pointsCredited;

    // Default Constructor
    public RecyclingRecord() {
        this.recordId = 0;
        this.recycler = null;
        this.material = null;
        this.weightKg = 0.0;
        this.earnedPoints = 0;
        this.status = "Pending";
        this.pointsCredited = false;
    }

    // Parameterized Constructor
    public RecyclingRecord(int recordId, Recycler recycler,
                           RecyclableMaterial material, double weightKg) {
        this.recordId = recordId;
        this.recycler = recycler;
        this.material = material;
        this.weightKg = weightKg;
        this.earnedPoints = 0;
        this.status = "Pending";
        this.pointsCredited = false;
    }

    // Getters
    public int getRecordId() {
        return recordId;
    }

    public Recycler getRecycler() {
        return recycler;
    }

    public RecyclableMaterial getMaterial() {
        return material;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public int getEarnedPoints() {
        return earnedPoints;
    }

    public String getStatus() {
        return status;
    }

    // Validate weight
    public boolean validateWeight(double weightKg) {
        return Double.isFinite(weightKg) && weightKg > 0;
    }

    // Update weight only while pending
    public synchronized void updateWeight(double weightKg) {
        if ("Pending".equals(status)
                && !pointsCredited
                && validateWeight(weightKg)) {
            this.weightKg = weightKg;
        }
    }

    // Approve a valid pending record
    public synchronized void approve(int verifiedPoints) {
        if ("Pending".equals(status)
                && !pointsCredited
                && validateWeight(weightKg)
                && material != null
                && verifiedPoints >= 0) {

            this.earnedPoints = verifiedPoints;
            this.status = "Approved";
        }
    }

    // Reject a pending record
    public synchronized void reject() {
        if ("Pending".equals(status)
                && !pointsCredited) {

            this.status = "Rejected";
            this.earnedPoints = 0;
        }
    }

    // Credit points only once
    public synchronized boolean markPointsCredited() {
        if ("Approved".equals(status)
                && !pointsCredited) {

            this.pointsCredited = true;
            return true;
        }

        return false;
    }
}

