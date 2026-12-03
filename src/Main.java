
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create system users
        Admin admin = new Admin(
                1, "Admin", "admin@example.com",
                "Admin123", 1);

        Recycler recycler = new Recycler(
                2, "Recycler", "recycler@example.com",
                "Recycle123");

        CollectionStaff staff = new CollectionStaff(
                3, "Staff", "staff@example.com",
                "Staff123", "S01", "Morning");

        User regularUser = new User(
                4, "Regular User",
                "user@example.com", "User123");

        // Register users
        if (!admin.addUser(recycler)
                || !admin.addUser(staff)
                || !admin.addUser(regularUser)) {

            System.out.println("Registration failed.");
            input.close();
            return;
        }

        // Create recyclable materials
        RecyclableMaterial[] materials = {
            new Paper("P01", 0.0, 3.0,
                    "Cardboard", "Paper"),
            new Plastic("PL01", 0.0, 5.0,
                    "PET", "Plastic"),
            new Metal("M01", 0.0, 10.0,
                    "Aluminum", "Metal")
        };

        // Create available rewards
        Reward[] rewards = {
            new Reward(1, "Reusable Bag", 20, 5),
            new Reward(2, "Water Bottle", 50, 3),
            new Reward(3, "Gift Voucher", 100, 2)
        };

        // Add materials and rewards to Admin
        for (RecyclableMaterial material : materials) {
            admin.addMaterial(material);
        }

        for (Reward reward : rewards) {
            admin.addReward(reward);
        }

        int nextRecordId = 1;

        System.out.println("====================================");
        System.out.println("  RECYCLING REWARD SYSTEM");
        System.out.println("====================================");

        // Main login loop
        while (true) {

            System.out.println("\n========== LOGIN MENU ==========");
            System.out.println("1. Login");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            String loginChoice = input.nextLine().trim();

            if (loginChoice.equals("0")) {
                System.out.println("Goodbye!");
                break;
            }

            if (!loginChoice.equals("1")) {
                System.out.println("Invalid choice.");
                continue;
            }

            // Get login information
            System.out.print("Enter email: ");
            String email = input.nextLine().trim();

            System.out.print("Enter password: ");
            String password = input.nextLine();

            User loggedInUser = null;

            // Authenticate Admin
            if (admin.login(email, password)) {
                loggedInUser = admin;
            } else {

                // Search registered users
                User foundUser = admin.searchUser(email);

                if (foundUser != null
                        && foundUser.login(email, password)) {
                    loggedInUser = foundUser;
                }
            }

            // Check login result
            if (loggedInUser == null) {
                System.out.println("Invalid email or password.");
                continue;
            }

            System.out.println("\nLogin successful!");
            System.out.println("Welcome, " + loggedInUser.getName());
            System.out.println("Role: " + loggedInUser.getRole());

            boolean loggedIn = true;

            // Role-based dashboards
            while (loggedIn) {

                try {

                    // ADMIN DASHBOARD
                    if (loggedInUser instanceof Admin) {

                        System.out.println("\n========== ADMIN DASHBOARD ==========");
                        System.out.println("1. Update Material Points");
                        System.out.println("2. Update Reward Points");
                        System.out.println("3. Delete Recycling Material");
                        System.out.println("4. View Available Materials");
                        System.out.println("5. Logout");

                        System.out.print("Enter choice: ");

                        int choice = Integer.parseInt(
                                input.nextLine().trim());

                        switch (choice) {

                            case 1:
                                System.out.print("Enter Material ID: ");
                                String materialId = input.nextLine().trim();

                                System.out.print("Enter new points value: ");
                                double points = Double.parseDouble(
                                        input.nextLine().trim());

                                if (admin.updatePointValue(
                                        materialId, points)) {
                                    System.out.println(
                                            "Material points updated successfully.");
                                } else {
                                    System.out.println("Update failed.");
                                }
                                break;

                            case 2:
                                System.out.print("Enter Reward ID: ");
                                int rewardId = Integer.parseInt(
                                        input.nextLine().trim());

                                System.out.print("Enter new required points: ");
                                int newPoints = Integer.parseInt(
                                        input.nextLine().trim());

                                if (admin.updateRewardPoints(
                                        rewardId, newPoints)) {
                                    System.out.println(
                                            "Reward points updated successfully.");
                                } else {
                                    System.out.println("Update failed.");
                                }
                                break;

                            case 3:
                                System.out.println(
                                        "\n--- Available Materials ---");
                                displayAvailableMaterials(materials);

                                System.out.print(
                                        "Enter Material ID to delete: ");

                                String materialIdToDelete =
                                        input.nextLine().trim();

                                if (admin.removeMaterial(
                                        materialIdToDelete)) {

                                    // Also remove it from the main system list
                                    materials = removeMaterialFromArray(
                                            materials, materialIdToDelete);

                                    System.out.println(
                                            "Material deleted successfully.");
                                    System.out.println(
                                            "It is no longer available to users.");

                                } else {

                                    System.out.println(
                                            "Material not found. Deletion failed.");
                                }
                                break;

                            case 4:
                                displayAvailableMaterials(materials);
                                break;

                            case 5:
                                loggedInUser.logout();
                                loggedIn = false;
                                System.out.println(
                                        "Logged out successfully.");
                                break;

                            default:
                                System.out.println("Invalid choice.");
                        }
                    }

                    // RECYCLER DASHBOARD
                    else if (loggedInUser instanceof Recycler) {

                        System.out.println("\n========== RECYCLER DASHBOARD ==========");
                        System.out.println("1. Submit Recycling Material");
                        System.out.println("2. View Points Balance");
                        System.out.println("3. View Recycling History");
                        System.out.println("4. Redeem Reward");
                        System.out.println("5. Logout");

                        System.out.print("Enter choice: ");

                        int choice = Integer.parseInt(
                                input.nextLine().trim());

                        switch (choice) {

                            case 1:
                                if (submitMaterial(
                                        input, recycler,
                                        materials, nextRecordId)) {
                                    nextRecordId++;
                                }
                                break;

                            case 2:
                                System.out.println(
                                        "Points: "
                                        + recycler.getPointsBalance());
                                break;

                            case 3:
                                System.out.println(
                                        "\n--- Recycling History ---");
                                recycler.viewRecyclingHistory();
                                break;

                            case 4:
                                redeemReward(input, recycler, rewards);
                                break;

                            case 5:
                                loggedInUser.logout();
                                loggedIn = false;
                                System.out.println(
                                        "Logged out successfully.");
                                break;

                            default:
                                System.out.println("Invalid choice.");
                        }
                    }

                    // COLLECTION STAFF DASHBOARD
                    else if (loggedInUser instanceof CollectionStaff) {

                        System.out.println("\n========== STAFF DASHBOARD ==========");
                        System.out.println("1. Review Submission");
                        System.out.println("2. Logout");

                        System.out.print("Enter choice: ");

                        int choice = Integer.parseInt(
                                input.nextLine().trim());

                        switch (choice) {

                            case 1:
                                reviewSubmission(
                                        input, recycler, staff);
                                break;

                            case 2:
                                loggedInUser.logout();
                                loggedIn = false;
                                System.out.println(
                                        "Logged out successfully.");
                                break;

                            default:
                                System.out.println("Invalid choice.");
                        }
                    }

                    // REGULAR USER DASHBOARD
                    else {

                        System.out.println("\n========== USER DASHBOARD ==========");
                        System.out.println("1. View Profile");
                        System.out.println("2. View Available Materials");
                        System.out.println("3. Logout");

                        System.out.print("Enter choice: ");

                        int choice = Integer.parseInt(
                                input.nextLine().trim());

                        switch (choice) {

                            case 1:
                                System.out.println("\n--- User Profile ---");
                                System.out.println(
                                        "Name: " + loggedInUser.getName());
                                System.out.println(
                                        "Email: " + loggedInUser.getEmail());
                                System.out.println(
                                        "Role: " + loggedInUser.getRole());
                                break;

                            case 2:
                                displayAvailableMaterials(materials);
                                break;

                            case 3:
                                loggedInUser.logout();
                                loggedIn = false;
                                System.out.println(
                                        "Logged out successfully.");
                                break;

                            default:
                                System.out.println("Invalid choice.");
                        }
                    }

                } catch (NumberFormatException e) {

                    System.out.println(
                            "Invalid input. Enter a valid number.");

                } catch (IllegalArgumentException e) {

                    System.out.println(
                            "Error: " + e.getMessage());
                }
            }
        }

        input.close();
    }

    // Display currently available materials
    private static void displayAvailableMaterials(
            RecyclableMaterial[] materials) {

        System.out.println("\n--- Available Recycling Materials ---");

        boolean found = false;

        for (RecyclableMaterial material : materials) {

            if (material != null) {
                System.out.println(
                        material.getMaterialID() + " - "
                        + material.getClass().getSimpleName());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No materials are currently available.");
        }
    }

    // Remove a material from Main's materials array
    private static RecyclableMaterial[] removeMaterialFromArray(
            RecyclableMaterial[] materials, String materialId) {

        int remainingCount = 0;

        for (RecyclableMaterial material : materials) {
            if (material != null
                    && !material.getMaterialID()
                            .equalsIgnoreCase(materialId)) {
                remainingCount++;
            }
        }

        RecyclableMaterial[] updatedMaterials =
                new RecyclableMaterial[remainingCount];

        int index = 0;

        for (RecyclableMaterial material : materials) {
            if (material != null
                    && !material.getMaterialID()
                            .equalsIgnoreCase(materialId)) {
                updatedMaterials[index++] = material;
            }
        }

        return updatedMaterials;
    }

    // Submit recycling material
    private static boolean submitMaterial(
            Scanner input,
            Recycler recycler,
            RecyclableMaterial[] materials,
            int recordId) {

        System.out.println("\n--- Select Material ---");

        int availableCount = 0;

        for (RecyclableMaterial material : materials) {
            if (material != null) {
                availableCount++;
                System.out.println(
                        availableCount + ". "
                        + material.getClass().getSimpleName()
                        + " (" + material.getMaterialID() + ")");
            }
        }

        if (availableCount == 0) {
            System.out.println("No recycling materials are available.");
            return false;
        }

        System.out.print("Enter material choice: ");

        int choice = Integer.parseInt(
                input.nextLine().trim());

        if (choice < 1 || choice > availableCount) {
            System.out.println("Invalid material choice.");
            return false;
        }

        // Find the selected material
        RecyclableMaterial selectedMaterial = null;
        int currentChoice = 0;

        for (RecyclableMaterial material : materials) {
            if (material != null) {
                currentChoice++;

                if (currentChoice == choice) {
                    selectedMaterial = material;
                    break;
                }
            }
        }

        System.out.print("Enter weight in kg: ");

        double weight = Double.parseDouble(
                input.nextLine().trim());

        if (!recycler.validateWeight(weight)) {
            System.out.println("Invalid weight.");
            return false;
        }

        if (recycler.submitMaterial(
                selectedMaterial, weight, recordId)) {

            System.out.println("Submission successful!");
            System.out.println("Record ID: " + recordId);
            System.out.println("Status: Pending");

            return true;
        }

        System.out.println("Submission failed.");
        return false;
    }

    // Review recycling submission
    private static void reviewSubmission(
            Scanner input,
            Recycler recycler,
            CollectionStaff staff) {

        System.out.println("\n--- Review Submission ---");

        recycler.viewRecyclingHistory();

        System.out.print("Enter record ID: ");

        int id = Integer.parseInt(
                input.nextLine().trim());

        RecyclingRecord record =
                recycler.findRecordById(id);

        if (record == null) {
            System.out.println("Record not found.");
            return;
        }

        if (!"Pending".equals(record.getStatus())) {
            System.out.println(
                    "This submission has already been reviewed.");
            return;
        }

        System.out.println("1. Approve");
        System.out.println("2. Reject");

        System.out.print("Enter choice: ");

        int decision = Integer.parseInt(
                input.nextLine().trim());

        if (decision == 1) {

            if (!staff.verifySubmission(record)) {
                System.out.println("Verification failed.");
                return;
            }

            staff.approveSubmission(record);

            if ("Approved".equals(record.getStatus())) {

                System.out.println("Submission approved.");

                if (recycler.creditApprovedRecord(record)) {
                    System.out.println(
                            "Points credited: "
                            + record.getEarnedPoints());
                }

            } else {
                System.out.println("Approval failed.");
            }

        } else if (decision == 2) {

            staff.rejectSubmission(record);

            System.out.println(
                    "Status: " + record.getStatus());

        } else {
            System.out.println("Invalid choice.");
        }
    }

    // Redeem reward
    private static void redeemReward(
            Scanner input,
            Recycler recycler,
            Reward[] rewards) {

        System.out.println("\n--- Available Rewards ---");

        System.out.println(
                "Your points: " + recycler.getPointsBalance());

        for (int i = 0; i < rewards.length; i++) {

            System.out.println((i + 1) + ". "
                    + rewards[i].getRewardName()
                    + " | Required points: "
                    + rewards[i].getRequiredPoints()
                    + " | Stock: "
                    + rewards[i].getStock());
        }

        System.out.print("Select a reward: ");

        int choice = Integer.parseInt(
                input.nextLine().trim());

        if (choice < 1 || choice > rewards.length) {
            System.out.println("Invalid reward choice.");
            return;
        }

        Reward reward = rewards[choice - 1];

        if (!reward.isAvailable()) {

            System.out.println("Reward is out of stock.");

        } else if (!reward.canRedeem(
                recycler.getPointsBalance())) {

            System.out.println("Insufficient points.");

        } else if (recycler.redeemReward(reward)) {

            System.out.println("Reward redeemed successfully!");

            System.out.println(
                    "Remaining points: "
                    + recycler.getPointsBalance());

            System.out.println(
                    "Remaining stock: " + reward.getStock());

        } else {

            System.out.println("Reward redemption failed.");
        }
    }
}
