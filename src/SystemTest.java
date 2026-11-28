
public class SystemTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void test(String name, boolean result) {
        if (result) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name);
            failed++;
        }
    }

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println(" RECYCLING SYSTEM TEST SUITE");
        System.out.println("================================");

        // =====================================
        // 1. PERSON SUPERCLASS TESTS
        // =====================================

        Person person = new Person(
                "Test Person", "person@example.com");

        test("Person parameterized constructor",
                "Test Person".equals(person.getName())
                && "person@example.com".equals(person.getEmail()));

        test("Person getters return correct values",
                person.getName() != null
                && person.getEmail() != null);

        // =====================================
        // 2. USER INHERITANCE TESTS
        // =====================================

        User user = new User(
                200, "Test User",
                "user@example.com", "Password123");

        test("User parameterized constructor",
                user.getUserId() == 200);

        test("User inherits name and email from Person",
                "Test User".equals(user.getName())
                && "user@example.com".equals(user.getEmail()));

        test("User successfully updates inherited profile",
                user.updateProfile(
                        "Updated User", "updated@example.com")
                && "Updated User".equals(user.getName())
                && "updated@example.com".equals(user.getEmail()));

        test("User rejects invalid email during profile update",
                !user.updateProfile(
                        "Another User", "invalid-email")
                && "Updated User".equals(user.getName())
                && "updated@example.com".equals(user.getEmail()));

        // =====================================
        // 3. SUBCLASS INHERITANCE TESTS
        // =====================================

        Recycler recycler = new Recycler(
                100, "Test Recycler",
                "test@example.com", "Test123");

        CollectionStaff staff = new CollectionStaff(
                101, "Test Staff",
                "staff@example.com", "Staff123",
                "S01", "Morning");

        Admin admin = new Admin();

        test("Recycler inherits from Person through User",
                recycler instanceof Person);

        test("Admin inherits from Person through User",
                admin instanceof Person);

        test("CollectionStaff inherits from Person through User",
                staff instanceof Person);

        // =====================================
        // 4. EXISTING RECYCLING SYSTEM TESTS
        // =====================================

        Paper paper = new Paper(
                "P01", 0.0, 3.0, "Cardboard", "Paper");

        Metal metal = new Metal(
                "M01", 0.0, 10.0, "Aluminum", "Metal");

        Plastic plastic = new Plastic(
                "PL01", 0.0, 5.0, "PET", "Plastic");

        // 1. Initial balance
        test("Initial points balance is zero",
                recycler.getPointsBalance() == 0);

        // 2. Invalid weights
        test("Reject zero weight",
                !recycler.submitMaterial(paper, 0, 10));

        test("Reject negative weight",
                !recycler.submitMaterial(paper, -2, 11));

        test("Reject NaN weight",
                !recycler.submitMaterial(paper, Double.NaN, 12));

        test("Reject infinite weight",
                !recycler.submitMaterial(paper,
                        Double.POSITIVE_INFINITY, 13));

        // 3. Submit valid material
        test("Submit paper successfully",
                recycler.submitMaterial(paper, 2.0, 1));

        RecyclingRecord record =
                recycler.findRecordById(1);

        test("New record starts as Pending",
                record != null &&
                "Pending".equals(record.getStatus()));

        // 4. Pending records must not earn points
        test("Pending record cannot receive points",
                !recycler.creditApprovedRecord(record));

        test("Pending record earns zero points",
                recycler.getPointsBalance() == 0);

        // 5. Approve submission
        test("Staff verifies pending submission",
                staff.verifySubmission(record));

        staff.approveSubmission(record);

        test("Submission becomes Approved",
                "Approved".equals(record.getStatus()));

        test("Approved record earns 6 points",
                record.getEarnedPoints() == 6);

        // 6. Credit points
        test("Credit approved points successfully",
                recycler.creditApprovedRecord(record));

        test("Balance becomes 6",
                recycler.getPointsBalance() == 6);

        test("Prevent duplicate points",
                !recycler.creditApprovedRecord(record));

        test("Balance remains 6 after duplicate attempt",
                recycler.getPointsBalance() == 6);

        // 7. Reject another submission
        test("Submit plastic successfully",
                recycler.submitMaterial(plastic, 2.0, 2));

        RecyclingRecord rejected =
                recycler.findRecordById(2);

        staff.rejectSubmission(rejected);

        test("Submission becomes Rejected",
                "Rejected".equals(rejected.getStatus()));

        test("Rejected record cannot earn points",
                !recycler.creditApprovedRecord(rejected));

        test("Rejected record earns zero points",
                recycler.getPointsBalance() == 6);

        // 8. Test insufficient points
        Reward reward = new Reward(
                1, "Reusable Bag", 20, 1);

        test("Cannot redeem with insufficient points",
                !recycler.redeemReward(reward));

        test("Failed redemption does not reduce stock",
                reward.getStock() == 1);

        test("Failed redemption does not reduce balance",
                recycler.getPointsBalance() == 6);

        // 9. Earn enough points
        test("Submit metal successfully",
                recycler.submitMaterial(metal, 2.0, 3));

        RecyclingRecord metalRecord =
                recycler.findRecordById(3);

        staff.approveSubmission(metalRecord);

        test("Metal submission approved",
                "Approved".equals(metalRecord.getStatus()));

        test("Credit metal points",
                recycler.creditApprovedRecord(metalRecord));

        test("Balance becomes 26",
                recycler.getPointsBalance() == 26);

        // 10. Successful reward redemption
        test("Redeem reward successfully",
                recycler.redeemReward(reward));

        test("Balance becomes 6 after redemption",
                recycler.getPointsBalance() == 6);

        test("Reward stock becomes zero",
                reward.getStock() == 0);

        test("Cannot redeem out-of-stock reward",
                !recycler.redeemReward(reward));

        // =====================================
        // FINAL TEST REPORT
        // =====================================

        System.out.println("\n================================");
        System.out.println(" TEST RESULTS");
        System.out.println("================================");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total:  " + (passed + failed));

        if (failed == 0) {
            System.out.println("\nALL TESTS PASSED!");
        } else {
            System.out.println("\nSOME TESTS FAILED!");
        }
    }
}
