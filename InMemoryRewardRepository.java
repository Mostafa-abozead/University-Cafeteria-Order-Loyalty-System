package cafeteria;
import java.util.*;
import java.util.stream.Collectors;
public class InMemoryRewardRepository implements RewardRepository {
    private final Map<Integer, Reward> data = new HashMap<>();
    public Optional<Reward> findById(int id){ return Optional.ofNullable(data.get(id)); }
    public java.util.List<Reward> findAllActive(){
        return data.values().stream().filter(Reward::isActive).collect(Collectors.toList());
    }
    public void save(Reward r){ data.put(r.getRewardId(), r); }
}