package cafeteria;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderManager implements IOrderOperations {
    private final OrderRepository oRepo;
    private final StudentRepository sRepo;
    private final ILoyaltyOperations loyalty;
    private final AtomicInteger seq = new AtomicInteger(1000);

    public OrderManager(OrderRepository oRepo, StudentRepository sRepo, ILoyaltyOperations loyalty){
        this.oRepo = oRepo; this.sRepo = sRepo; this.loyalty = loyalty;
    }

    public Order createOrder(int studentId, List<OrderItem> items, String specialInstructions){
        if(sRepo.findById(studentId).isEmpty()) throw new IllegalArgumentException("Student not found");
        Order o = new Order(seq.getAndIncrement(), studentId, LocalDateTime.now(), specialInstructions);
        for(OrderItem it: items) o.addItem(it);
        oRepo.save(o);
        // add points equal to rounded payable total
        loyalty.addPoints(studentId, (int)Math.round(o.getPayableTotal()));
        return o;
    }

    public boolean cancelOrder(int orderId){
        var opt = oRepo.findById(orderId);
        if(opt.isEmpty()) return false;
        var o = opt.get();
        if(o.getStatus()==OrderStatus.CANCELLED || o.getStatus()==OrderStatus.COMPLETED) return false;
        o.setStatus(OrderStatus.CANCELLED);
        oRepo.save(o);
        return true;
    }

    public String trackOrder(int orderId){
        return oRepo.findById(orderId).map(o -> o.getStatus().name()).orElse("NOT_FOUND");
    }

    public double calculateTotal(int orderId){
        return oRepo.findById(orderId).map(Order::getPayableTotal).orElse(0.0);
    }

    public boolean updateStatus(int orderId, String newStatus){
        var opt = oRepo.findById(orderId);
        if(opt.isEmpty()) return false;
        var o = opt.get();
        try {
            OrderStatus st = OrderStatus.valueOf(newStatus.toUpperCase());
            o.setStatus(st);
            oRepo.save(o);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    public boolean applyDiscount(int orderId, String discountCode){
        var opt = oRepo.findById(orderId);
        if(opt.isEmpty()) return false;
        var o = opt.get();
        double d = 0.0;
        if("FIXED10".equalsIgnoreCase(discountCode)) d = 10.0;
        else if("PCT10".equalsIgnoreCase(discountCode)) d = o.getTotalAmount() * 0.10;
        o.setDiscountApplied(Math.min(o.getTotalAmount(), d));
        oRepo.save(o);
        return true;
    }

    public Optional<Order> getOrder(int orderId){ return oRepo.findById(orderId); }
}