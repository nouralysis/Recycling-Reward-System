
public class Recycler extends User {

    private int pointsBalance;
    private RecyclingRecord[] recyclingHistory;
    private int recordCount;

    // Default constructor
    public Recycler() {
        super();
        role = "Recycler";
        pointsBalance = 0;
        recyclingHistory = new RecyclingRecord[100];
        recordCount = 0;
    }

    // Parameterized constructor
    public Recycler(int userId, String name, String email, String password) {
        super(userId, name, email, password);
        role = "Recycler";
        pointsBalance = 0;
        recyclingHistory = new RecyclingRecord[100];
        recordCount = 0;
    }

    // Register recycler
    public boolean register(User[] existingUsers) {
        if (existingUsers == null) {
            return false;
        }

        for (User user : existingUsers) {
            if (user != null &&
                (user.getUserId() == getUserId() ||
                 (user.getEmail() != null &&
                  getEmail() != null &&
                  user.getEmail().equalsIgnoreCase(getEmail())))) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String getRole() {
        return role;
    }

    // Submit material
    public boolean submitMaterial(RecyclableMaterial material,
                                  double weight) {
        if (material == null || !validateWeight(weight)) {
            return false;
        }

        RecyclingRecord record = new RecyclingRecord(
            recordCount + 1, this, material, weight
        );

        return addRecyclingRecord(record);
    }

    // Submit material with record ID
    public boolean submitMaterial(RecyclableMaterial material,
                                  double weight, int recordId) {
        if (material == null || !validateWeight(weight) ||
            recordId <= 0 || findRecordById(recordId) != null) {
            return false;
        }

        RecyclingRecord record = new RecyclingRecord(
            recordId, this, material, weight
        );

        return addRecyclingRecord(record);
    }

    // Add recycling record
    public boolean addRecyclingRecord(RecyclingRecord record) {
        if (record == null ||
            recordCount >= recyclingHistory.length) {
            return false;
        }

        if (findRecordById(record.getRecordId()) != null) {
            return false;
        }

        recyclingHistory[recordCount] = record;
        recordCount++;
        return true;
    }

    // Find record by ID
    public RecyclingRecord findRecordById(int recordId) {
        for (int i = 0; i < recordCount; i++) {
            if (recyclingHistory[i].getRecordId() == recordId) {
                return recyclingHistory[i];
            }
        }

        return null;
    }

    // View recycling history
    public void viewRecyclingHistory() {
        for (int i = 0; i < recordCount; i++) {
            System.out.println(
                recyclingHistory[i].getRecordId()
                + " - " + recyclingHistory[i].getStatus()
            );
        }
    }

    // Get points balance
    public int getPointsBalance() {
        return pointsBalance;
    }

    // Credit approved record
    public boolean creditApprovedRecord(RecyclingRecord record) {
        if (record == null || !record.markPointsCredited()) {
            return false;
        }

        pointsBalance += record.getEarnedPoints();
        return true;
    }

    // Redeem reward
    public boolean redeemReward(Reward reward) {
        if (reward == null) {
            return false;
        }

        int oldBalance = pointsBalance;
        int newBalance = reward.redeem(pointsBalance);

        if (newBalance == oldBalance) {
            return false;
        }

        pointsBalance = newBalance;
        return true;
    }

    // Validate weight
    public boolean validateWeight(double weight) {
        return Double.isFinite(weight) && weight > 0;
    }
}
