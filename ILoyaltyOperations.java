package cafeteria;
import java.util.List;
public interface ILoyaltyOperations {
    int getPointsBalance(int studentId);
    void addPoints(int studentId, int amount);
    boolean redeemReward(int studentId, int rewardId);
    List<String> getRewardHistory(int studentId);
    java.util.List<Reward> getAvailableRewards(int studentId);
}