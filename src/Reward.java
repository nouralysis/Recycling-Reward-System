// CSC231 - Recycling Reward System
// Member 5 - Reward class

// Represents a reward that recyclers can redeem using their earned points.
public class Reward {

    // Private attributes (Encapsulation)
    private int rewardId;          // Unique reward identification number
    private String rewardName;     // Name of the reward
    private int requiredPoints;    // Points needed to redeem one reward
    private int stock;             // Number of available rewards

    // Default constructor: creates a reward with predefined initial values.
    public Reward() {
        rewardId = 0;
        rewardName = "";
        requiredPoints = 1;
        stock = 0;
    }

    // Parameterized constructor: initializes a reward using provided values.
    public Reward(int rewardId, String rewardName,
                  int requiredPoints, int stock) {

        // Validate the ID, required points and stock.
        // Reward ID and required points must be positive.
        // Stock cannot be negative.
        if (rewardId <= 0 || requiredPoints <= 0 || stock < 0) {
            throw new IllegalArgumentException("Invalid reward values");
        }

        // Reject null, empty or whitespace-only reward names.
        if (rewardName == null || rewardName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid reward name");
        }

        // Use "this" to distinguish instance variables from parameters.
        this.rewardId = rewardId;
        this.rewardName = rewardName;
        this.requiredPoints = requiredPoints;
        this.stock = stock;
    }

    // Getters: allow other classes to read private attributes.

    // Return the reward identification number.
    public int getRewardId() {
        return rewardId;
    }

    // Return the reward name.
    public String getRewardName() {
        return rewardName;
    }

    // Return the points required to redeem one reward.
    public int getRequiredPoints() {
        return requiredPoints;
    }

    // Return the available quantity.
    public int getStock() {
        return stock;
    }

    // Availability methods

    // Check whether at least one reward is available.
    public boolean isAvailable() {
        return stock > 0;
    }

    // Method overloading: check availability for a specific quantity.
    public boolean isAvailable(int quantity) {

        // The requested quantity must be positive and must not exceed the available stock.
        return quantity > 0 && stock >= quantity;
    }
    // Check if enough points and stock are available
    
    // Check whether the recycler has enough points to redeem one reward.
    public boolean canRedeem(int pointsBalance) {

        // Both sufficient points and available stock are required.
        return (pointsBalance >= requiredPoints) && isAvailable();
    }

    // Method overloading: check eligibility for multiple rewards.
    public boolean canRedeem(int pointsBalance, int quantity) {

        // Check stock availability and the total required points.
        // Use long to prevent integer overflow during multiplication.
        return isAvailable(quantity) &&
               pointsBalance >= (long) requiredPoints * quantity;
    }

    // Redemption methods

    // Redeem one reward if all requirements are satisfied.
    public int redeem(int pointsBalance) {

        if (canRedeem(pointsBalance)) {

            // Reduce the available stock by one.
            stock--;

            // Return the remaining points balance to the Recycler.
            return pointsBalance - requiredPoints;
        }

        // If redemption fails, keep the original balance and stock.
        return pointsBalance;
    }

    // Method overloading: redeem multiple rewards.
    public int redeem(int pointsBalance, int quantity) {

        if (canRedeem(pointsBalance, quantity)) {

            // Reduce stock by the redeemed quantity.
            stock -= quantity;

            // Deduct the total required points and return the balance.
            return pointsBalance - (requiredPoints * quantity);
        }

        // Failed redemption must not change points or stock.
        return pointsBalance;
    }

    // Update methods: allow the Admin to modify reward information.

    public void updateStock(int newStock) {

        // Accept zero or positive stock values only.
        // Invalid values leave the original stock unchanged.
        if (newStock >= 0) {
            stock = newStock;
        }
    }

    public void updateName(String newName) {

        // Validate the new name before updating the attribute.
        if (newName != null && !newName.trim().isEmpty()) {
            rewardName = newName;
        }
    }

    public void updateRequiredPoints(int newRequiredPoints) {

        // Required points must be positive to prevent invalid reward costs.
        if (newRequiredPoints > 0) {
            requiredPoints = newRequiredPoints;
        }
    }
}
