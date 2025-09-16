package cafeteria;
import java.util.*;
import java.util.stream.Collectors;
public class InMemoryMenuItemRepository implements MenuItemRepository {
    private final Map<Integer, MenuItem> data = new HashMap<>();
    public Optional<MenuItem> findById(int id){ return Optional.ofNullable(data.get(id)); }
    public void save(MenuItem m){ data.put(m.getItemId(), m); }
    public void delete(int id){ data.remove(id); }
    public java.util.List<MenuItem> findAll(){ return new ArrayList<>(data.values()); }
    public java.util.List<MenuItem> findByCategory(Category c){
        return data.values().stream().filter(i -> i.getCategory()==c).collect(Collectors.toList());
    }
}