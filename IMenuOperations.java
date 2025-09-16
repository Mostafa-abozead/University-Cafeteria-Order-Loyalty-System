package cafeteria;
import java.util.List;
import java.util.Map;
public interface IMenuOperations {
    java.util.List<MenuItem> browseMenu(String category);
    java.util.List<MenuItem> searchMenu(String query);
    boolean addMenuItem(MenuItem item);
    boolean updateMenuItem(int itemId, Map<String, Object> newData);
    boolean removeMenuItem(int itemId);
}