package cafeteria;
import java.util.List;
import java.util.Optional;
public interface IOrderOperations {
    Order createOrder(int studentId, List<OrderItem> items, String specialInstructions);
    boolean cancelOrder(int orderId);
    String trackOrder(int orderId);
    double calculateTotal(int orderId);
    boolean updateStatus(int orderId, String newStatus);
    boolean applyDiscount(int orderId, String discountCode);
    Optional<Order> getOrder(int orderId);
}