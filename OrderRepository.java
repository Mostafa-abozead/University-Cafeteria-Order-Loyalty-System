package cafeteria;
import java.util.*;
public interface OrderRepository {
    Optional<Order> findById(int id);
    void save(Order o);
    java.util.List<Order> findAll();
    java.util.List<Order> findByStatus(OrderStatus s);
}