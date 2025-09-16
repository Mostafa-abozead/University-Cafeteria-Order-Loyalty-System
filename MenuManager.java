package cafeteria;
import java.util.*;
import java.util.stream.Collectors;
public class MenuManager implements IMenuOperations {
    private final MenuItemRepository repo;
    public MenuManager(MenuItemRepository repo){ this.repo = repo; }

    public java.util.List<MenuItem> browseMenu(String category){
        Category c;
        try { c = Category.valueOf(category.toUpperCase()); }
        catch(Exception e){ return List.of(); }
        return repo.findByCategory(c);
    }

    public java.util.List<MenuItem> searchMenu(String query){
        String q = query.toLowerCase(java.util.Locale.ROOT);
        return repo.findAll().stream().filter(i ->
            i.getName().toLowerCase().contains(q) ||
            i.getDescription().toLowerCase().contains(q)
        ).collect(Collectors.toList());
    }

    public boolean addMenuItem(MenuItem item){ repo.save(item); return true; }

    public boolean updateMenuItem(int itemId, Map<String,Object> data){
        var opt = repo.findById(itemId);
        if(opt.isEmpty()) return false;
        var i = opt.get();
        if(data.containsKey("name")) i.setName((String)data.get("name"));
        if(data.containsKey("description")) i.setDescription((String)data.get("description"));
        if(data.containsKey("price")) i.setPrice(((Number)data.get("price")).doubleValue());
        if(data.containsKey("category")) i.setCategory((Category)data.get("category"));
        if(data.containsKey("available")) i.setAvailable((Boolean)data.get("available"));
        if(data.containsKey("preparationTime")) i.setPreparationTime(((Number)data.get("preparationTime")).intValue());
        repo.save(i);
        return true;
    }

    public boolean removeMenuItem(int itemId){
        if(repo.findById(itemId).isEmpty()) return false;
        repo.delete(itemId);
        return true;
    }
}