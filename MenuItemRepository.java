package cafeteria;
import java.util.*;
public interface MenuItemRepository {
    Optional<MenuItem> findById(int id);
    void save(MenuItem item);
    void delete(int id);
    java.util.List<MenuItem> findAll();
    java.util.List<MenuItem> findByCategory(Category c);
}