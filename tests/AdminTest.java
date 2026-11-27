public class AdminTest {
    public static void main(String[] args) {
        Admin admin = new Admin(1, "Test Admin", "admin@example.com", "test", 2);
        check("Admin".equals(((User) admin).getRole()), "Admin role");
        check("Admin".equals(new Admin().getRole()), "Default admin role");
        check(!"Admin".equals(new Recycler().getRole()), "Recycler role");
        check(admin.getAdminLevel() == 2, "Initial admin level");
        admin.setAdminLevel(3);
        check(admin.getAdminLevel() == 3, "Updated admin level");

        Recycler recycler = new Recycler(2, "Test Recycler", "recycler@example.com", "test");
        check(admin.addUser(recycler), "Add user");
        check(!admin.addUser(new User(2, "Duplicate ID", "other@example.com", "test")), "Reject duplicate ID");
        check(!admin.addUser(new User(3, "Duplicate email", "RECYCLER@example.com", "test")), "Reject duplicate email");
        check(!admin.addUser(new User(3, "Invalid email", "invalid", "test")), "Reject invalid email");
        check(admin.searchUser(2) == recycler, "Search by ID");
        check(admin.searchUser("RECYCLER@example.com") == recycler, "Search by email");

        for (int i = 3; i <= 15; i++) {
            check(admin.addUser(new User(i, "Test User", "user" + i + "@example.com", "test")), "Grow user array");
        }

        check(admin.removeUser(2), "Remove user");
        check(admin.searchUser(2) == null && admin.searchUser(15) != null, "Search after removal");
        check(!admin.removeUser(2), "Reject missing user");

        RecyclableMaterial material = new RecyclableMaterial("P1", 1, 2);
        check(admin.addMaterial(material), "Add material");
        check(!admin.addMaterial(new RecyclableMaterial("P1", 2, 3)), "Reject duplicate material");
        check(!admin.updatePointValue("P1", Double.NaN), "Reject invalid point value");
        check(admin.updatePointValue("P1", 4) && material.getPointsPerUnit() == 4, "Update material points");
        check(admin.removeMaterial("P1") && !admin.updatePointValue("P1", 5), "Remove material");

        Reward reward = new Reward(1, "Test Reward", 20, 3);
        check(admin.addReward(reward), "Add reward");
        check(!admin.addReward(new Reward(1, "Duplicate", 10, 1)), "Reject duplicate reward");
        check(!admin.updateRewardPoints(1, 0), "Reject zero reward cost");
        check(admin.updateRewardPoints(1, 25) && reward.getRequiredPoints() == 25, "Update reward points");
        check(admin.removeReward(1) && !admin.updateRewardPoints(1, 30), "Remove reward");

        System.out.println("Admin tests passed.");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}
