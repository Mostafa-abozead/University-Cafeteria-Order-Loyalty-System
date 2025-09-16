package cafeteria;
public class OrderItem {
    private int orderItemId;
    private int quantity;
    private double price;
    private String specialRequests;
    private MenuItem menuItem;

    public OrderItem(int orderItemId, MenuItem menuItem, int quantity, double price, String specialRequests) {
        this.orderItemId = orderItemId;
        this.menuItem = menuItem;
        this.quantity = quantity;
        this.price = price;
        this.specialRequests = specialRequests;
    }

    public int getOrderItemId() { return orderItemId; }
    public void setOrderItemId(int orderItemId) { this.orderItemId = orderItemId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getSpecialRequests() { return specialRequests; }
    public void setSpecialRequests(String specialRequests) { this.specialRequests = specialRequests; }
    public MenuItem getMenuItem() { return menuItem; }
    public void setMenuItem(MenuItem menuItem) { this.menuItem = menuItem; }
    public double getSubtotal(){ return price * quantity; }
}