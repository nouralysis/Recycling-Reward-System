
// CSC231 - Recycling Reward System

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

        // Register users
        admin.addUser(admin);
        admin.addUser(staff);

        if (!recycler.register(new User[]{admin, staff})
                || !admin.addUser(recycler)) {

            System.out.println("Registration failed.");
            input.close();
            return;
        }

        // Login
        if (!recycler.login("recycler@example.com",
                            "Recycle123")) {

            System.out.println("Login failed.");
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

        // Add materials and rewards
        for (RecyclableMaterial material : materials) {
            admin.addMaterial(material);
        }

        for (Reward reward : rewards) {
            admin.addReward(reward);
        }

        System.out.println("====================================");
        System.out.println(" WELCOME TO RECYCLING REWARD SYSTEM");
        System.out.println("====================================");

        int choice = 0;
        int nextRecordId = 1;

        do {

            displayMenu();

            if (!input.hasNextLine()) {
                break;
            }

            try {

                choice = Integer.parseInt(
                        input.nextLine().trim());

                switch (choice) {

                    case 1:
                        if (submitMaterial(input, recycler,
                                materials, nextRecordId)) {

                            nextRecordId++;
                        }
                        break;

                    case 2:
                        reviewSubmission(input, recycler, staff);
                        break;

                    case 3:
                        System.out.println("Current points balance: "
                                + recycler.getPointsBalance());
                        break;

                    case 4:
                        System.out.println("\n--- Recycling History ---");
                        recycler.viewRecyclingHistory();
                        break;

                    case 5:
                        redeemReward(input, recycler, rewards);
                        break;

                    case 6:
                        System.out.println("Thank you for recycling!");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Enter a valid number.");

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (java.util.NoSuchElementException e) {

                break;
            }

        } while (choice != 6);

        recycler.logout();
        System.out.println("Goodbye!");
        input.close();
    }

    // Display the main menu
    private static void displayMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Submit recycling material");
        System.out.println("2. Approve or reject a submission");
        System.out.println("3. View points balance");
        System.out.println("4. View recycling history");
        System.out.println("5. Redeem a reward");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    // Submit recycling material
    private static boolean submitMaterial(
            Scanner input, Recycler recycler,
            RecyclableMaterial[] materials, int recordId) {

        System.out.println("\n--- Select Material ---");
        System.out.println("1. Paper");
        System.out.println("2. Plastic");
        System.out.println("3. Metal");
        System.out.print("Enter material choice: ");

        int choice = Integer.parseInt(
                input.nextLine().trim());

        if (choice < 1 || choice > materials.length) {

            System.out.println("Invalid material choice.");
            return false;
        }

        System.out.print("Enter weight in kg: ");

        double weight = Double.parseDouble(
                input.nextLine().trim());

        if (!Double.isFinite(weight)
                || !recycler.validateWeight(weight)) {

            System.out.println(
                    "Invalid weight. Weight must be positive and finite.");
            return false;
        }

        if (recycler.submitMaterial(
                materials[choice - 1], weight, recordId)) {

            System.out.println(
                    "Submission successful! Record ID: " + recordId);

            System.out.println("Status: Pending");

            return true;
        }

        System.out.println("Submission failed.");
        return false;
    }

    // Approve or reject a recycling submission
    private static void reviewSubmission(
            Scanner input, Recycler recycler,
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
        System.out.print("Enter your choice: ");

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

                    System.out.println("Points credited: "
                            + record.getEarnedPoints());
                }

            } else {

                System.out.println("Approval failed.");
            }

        } else if (decision == 2) {

            staff.rejectSubmission(record);

            System.out.println("Status: "
                    + record.getStatus());

        } else {

            System.out.println("Invalid choice.");
        }
    }

    // Redeem an available reward
    private static void redeemReward(
            Scanner input, Recycler recycler,
            Reward[] rewards) {

        System.out.println("\n--- Available Rewards ---");

        System.out.println("Your points: "
                + recycler.getPointsBalance());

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

            System.out.println(
                    "Sorry, this reward is out of stock.");

        } else if (!reward.canRedeem(
                recycler.getPointsBalance())) {

            System.out.println("Insufficient points.");

        } else if (recycler.redeemReward(reward)) {

            System.out.println(
                    "Reward redeemed successfully!");

            System.out.println("Remaining points: "
                    + recycler.getPointsBalance());

            System.out.println("Remaining stock: "
                    + reward.getStock());

        } else {

            System.out.println("Reward redemption failed.");
        }
    }
}
