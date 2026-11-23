// CSC231 - Recycling Reward System
// TODO: Implement according to the MS2 UML.

public class CollectionStaff extends User {
    private String staffID;
    private String shift;

    // Default Constructor
    public CollectionStaff() {
        super();
        this.role = "CollectionStaff";
    }

    // Parameterized Constructor
    public CollectionStaff(int userId, String name,
                           String email, String password,
                           String staffID, String shift) {
        super(userId, name, email, password);
        this.staffID = staffID;
        this.shift = shift;
        this.role = "CollectionStaff";
    }

    // Getters and Setters
    public String getStaffID() {
        return staffID;
    }

    public void setStaffID(String staffID) {
        this.staffID = staffID;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    // Verify submission
    public boolean verifySubmission(RecyclingRecord record) {
        if (record == null || record.getMaterial() == null) {
            return false;
        }

        if (!"Pending".equals(record.getStatus())) {
            return false;
        }

        return record.validateWeight(record.getWeightKg());
    }

    // Approve submission
    public void approveSubmission(RecyclingRecord record) {
        if (!verifySubmission(record)) {
            return;
        }

        double points = record.getMaterial()
                .calculatePointsForWeight(record.getWeightKg());

        if (!Double.isFinite(points) || points < 0
                || points > Integer.MAX_VALUE) {
            return;
        }

        int verifiedPoints = (int) Math.floor(points);

        record.approve(verifiedPoints);
    }

    // Reject submission
    public void rejectSubmission(RecyclingRecord record) {
        if (record == null) {
            return;
        }

        if ("Pending".equals(record.getStatus())) {
            record.reject();
        }
    }

    // Update submission status
    public void updateStatus(RecyclingRecord record,
                             String status) {
        if (record == null || status == null) {
            return;
        }

        if ("Approved".equalsIgnoreCase(status)) {
            approveSubmission(record);
        } else if ("Rejected".equalsIgnoreCase(status)) {
            rejectSubmission(record);
        }
    }
}
