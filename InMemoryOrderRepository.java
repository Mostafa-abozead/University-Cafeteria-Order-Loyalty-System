package cafeteria;
import java.util.*;
import java.util.stream.Collectors;
public class InMemoryOrderRepository implements OrderRepository {
    private final Map<Integer, Order> data = new HashMap<>();
    public Optional<Order> findById(int id){ return Optional.ofNullable(data.get(id)); }
    public void save(Order o){ data.put(o.getOrderId(), o); }
    public java.util.List<Order> findAll(){ return new ArrayList<>(data.values()); }
    public java.util.List<Order> findByStatus(OrderStatus s){
        return data.values().stream().filter(o -> o.getStatus()==s).collect(Collectors.toList());
    }
}