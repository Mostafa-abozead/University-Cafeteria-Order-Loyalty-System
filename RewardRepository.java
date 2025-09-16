package cafeteria;
import java.util.*;
public interface RewardRepository {
    Optional<Reward> findById(int id);
    java.util.List<Reward> findAllActive();
    void save(Reward r);
}