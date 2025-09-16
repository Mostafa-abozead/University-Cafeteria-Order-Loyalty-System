package cafeteria;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private int orderId;
    private LocalDateTime orderDate;
    private OrderStatus status;
    private double totalAmount;
    private String specialInstructions;
    private final List<OrderItem> items = new ArrayList<>();
    private Payment payment;
    private double discountApplied;
    private int studentId;

    public Order(int orderId, int studentId, LocalDateTime orderDate, String specialInstructions) {
        this.orderId = orderId;
        this.studentId = studentId;
        this.orderDate = orderDate;
        this.specialInstructions = specialInstructions;
        this.status = OrderStatus.PENDING;
    }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public double getTotalAmount() { return items.stream().mapToDouble(OrderItem::getSubtotal).sum(); }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public String getSpecialInstructions() { return specialInstructions; }
    public void setSpecialInstructions(String specialInstructions) { this.specialInstructions = specialInstructions; }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }
    public void addItem(OrderItem item){ this.items.add(item); }
    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }
    public void setDiscountApplied(double discount) { this.discountApplied = discount; }
    public double getDiscountApplied(){ return discountApplied; }
    public double getPayableTotal(){ return Math.max(0, getTotalAmount() - discountApplied); }
    public int getStudentId(){ return studentId; }
}