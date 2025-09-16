package cafeteria;
public class Reward {
    private int rewardId;
    private String name;
    private String description;
    private int pointsRequired;
    private double discountAmount;
    private boolean isActive;

    public Reward(int rewardId, String name, String description, int pointsRequired, double discountAmount, boolean isActive) {
        this.rewardId = rewardId;
        this.name = name;
        this.description = description;
        this.pointsRequired = pointsRequired;
        this.discountAmount = discountAmount;
        this.isActive = isActive;
    }

    public int getRewardId() { return rewardId; }
    public void setRewardId(int rewardId) { this.rewardId = rewardId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getPointsRequired() { return pointsRequired; }
    public void setPointsRequired(int pointsRequired) { this.pointsRequired = pointsRequired; }
    public double getDiscountAmount() { return discountAmount; }
    public void setDiscountAmount(double discountAmount) { this.discountAmount = discountAmount; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}