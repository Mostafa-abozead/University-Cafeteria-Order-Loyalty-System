package cafeteria;
import java.util.*;

public class LoyaltyManager implements ILoyaltyOperations {
    private final StudentRepository sRepo;
    private final RewardRepository rRepo;
    private final Map<Integer, List<String>> history = new HashMap<>();
    private double pointsPerDollar = 1.0;

    public LoyaltyManager(StudentRepository sRepo, RewardRepository rRepo){
        this.sRepo = sRepo; this.rRepo = rRepo;
    }

    public void setPointsPerDollar(double v){ this.pointsPerDollar = v; }

    public int getPointsBalance(int studentId){
        return sRepo.findById(studentId).map(Student::getPointsBalance).orElse(0);
    }

    public void addPoints(int studentId, int amount){
        sRepo.findById(studentId).ifPresent(s -> {
            s.addPoints(amount);
            sRepo.save(s);
            history.computeIfAbsent(studentId, k -> new ArrayList<>())
                   .add("Earned " + amount + " points");
        });
    }

    public boolean redeemReward(int studentId, int rewardId){
        var sOpt = sRepo.findById(studentId);
        var rOpt = rRepo.findById(rewardId);
        if(sOpt.isEmpty() || rOpt.isEmpty()) return false;
        var s = sOpt.get(); var r = rOpt.get();
        if(!r.isActive() || s.getPointsBalance() < r.getPointsRequired()) return false;
        if(!s.deductPoints(r.getPointsRequired())) return false;
        sRepo.save(s);
        history.computeIfAbsent(studentId, k -> new ArrayList<>())
               .add("Redeemed: " + r.getName());
        return true;
    }

    public List<String> getRewardHistory(int studentId){
        return history.getOrDefault(studentId, List.of());
    }

    public java.util.List<Reward> getAvailableRewards(int studentId){
        return rRepo.findAllActive();
    }
}