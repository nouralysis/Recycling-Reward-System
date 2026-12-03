
// CSC231 - Recycling Reward System
import java.util.Arrays;

public class Admin extends User {
    private int adminLevel;
    private User[] users = new User[10];
    private int userCount;
    private RecyclableMaterial[] materials = new RecyclableMaterial[10];
    private int materialCount;
    private Reward[] rewards = new Reward[10];
    private int rewardCount;

    public Admin() {
        role = "Admin";
    }

    public Admin(int userId, String name, String email,
                 String password, int adminLevel) {
        super(userId, name, email, password);
        role = "Admin";
        this.adminLevel = adminLevel;
    }

    @Override
    public String getRole() {
        return role;
    }

    public int getAdminLevel() {
        return adminLevel;
    }

    public void setAdminLevel(int level) {
        adminLevel = level;
    }

    public boolean addUser(User user) {
        if (user == null
                || searchUser(user.getUserId()) != null
                || !validateEmail(user.getEmail())
                || searchUser(user.getEmail()) != null) {
            return false;
        }

        if (userCount == users.length) {
            users = Arrays.copyOf(users, users.length * 2);
        }

        users[userCount++] = user;
        return true;
    }

    public boolean removeUser(int userId) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUserId() == userId) {
                for (int j = i; j < userCount - 1; j++) {
                    users[j] = users[j + 1];
                }

                users[--userCount] = null;
                return true;
            }
        }
        return false;
    }

    public User searchUser(int userId) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUserId() == userId) {
                return users[i];
            }
        }
        return null;
    }

    public User searchUser(String email) {
        if (email == null) {
            return null;
        }

        for (int i = 0; i < userCount; i++) {
            if (email.equalsIgnoreCase(users[i].getEmail())) {
                return users[i];
            }
        }
        return null;
    }

    public boolean addMaterial(RecyclableMaterial material) {
        if (material == null
                || searchMaterial(material.getMaterialID()) != null) {
            return false;
        }

        if (materialCount == materials.length) {
            materials = Arrays.copyOf(materials, materials.length * 2);
        }

        materials[materialCount++] = material;
        return true;
    }

    // Removes a material from Admin's materials list.
    public boolean removeMaterial(String materialId) {
        if (materialId == null || materialId.trim().isEmpty()) {
            return false;
        }

        for (int i = 0; i < materialCount; i++) {
            if (materials[i] != null
                    && materials[i].getMaterialID()
                            .equalsIgnoreCase(materialId.trim())) {

                for (int j = i; j < materialCount - 1; j++) {
                    materials[j] = materials[j + 1];
                }

                materials[--materialCount] = null;
                return true;
            }
        }

        return false;
    }

    private RecyclableMaterial searchMaterial(String materialId) {
        if (materialId == null) {
            return null;
        }

        for (int i = 0; i < materialCount; i++) {
            if (materials[i] != null
                    && materials[i].getMaterialID()
                            .equalsIgnoreCase(materialId)) {
                return materials[i];
            }
        }

        return null;
    }

    public boolean addReward(Reward reward) {
        if (reward == null
                || searchReward(reward.getRewardId()) != null) {
            return false;
        }

        if (rewardCount == rewards.length) {
            rewards = Arrays.copyOf(rewards, rewards.length * 2);
        }

        rewards[rewardCount++] = reward;
        return true;
    }

    public boolean removeReward(int rewardId) {
        for (int i = 0; i < rewardCount; i++) {
            if (rewards[i].getRewardId() == rewardId) {
                for (int j = i; j < rewardCount - 1; j++) {
                    rewards[j] = rewards[j + 1];
                }

                rewards[--rewardCount] = null;
                return true;
            }
        }

        return false;
    }

    private Reward searchReward(int rewardId) {
        for (int i = 0; i < rewardCount; i++) {
            if (rewards[i].getRewardId() == rewardId) {
                return rewards[i];
            }
        }

        return null;
    }

    public boolean updatePointValue(String materialId,
                                     double newValue) {
        RecyclableMaterial material = searchMaterial(materialId);

        if (material == null
                || newValue < 0
                || !Double.isFinite(newValue)) {
            return false;
        }

        material.setPointsPerUnit(newValue);
        return true;
    }

    public boolean updateRewardPoints(int rewardId, int newPoints) {
        Reward reward = searchReward(rewardId);

        if (reward == null || newPoints <= 0) {
            return false;
        }

        reward.updateRequiredPoints(newPoints);
        return true;
    }
}
