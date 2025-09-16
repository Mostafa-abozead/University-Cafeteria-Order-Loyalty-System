package cafeteria;
public interface INotificationOperations {
    boolean sendOrderConfirmation(int orderId);
    boolean sendOrderReadyNotification(int orderId);
}