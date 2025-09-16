package cafeteria;
public class NotificationService implements INotificationOperations {
    private final String channel;
    public NotificationService(String channel){ this.channel = channel; }
    public boolean sendOrderConfirmation(int orderId){
        System.out.println("[" + channel + "] Order confirmation sent for #" + orderId);
        return true;
    }
    public boolean sendOrderReadyNotification(int orderId){
        System.out.println("[" + channel + "] Order READY for #" + orderId);
        return true;
    }
}