package cafeteria;
import java.util.*;
public class InMemoryStudentRepository implements StudentRepository {
    private final Map<Integer, Student> data = new HashMap<>();
    private final Map<String, Integer> emailIndex = new HashMap<>();

    public Optional<Student> findById(int id){ return Optional.ofNullable(data.get(id)); }
    public Optional<Student> findByEmail(String email){
        Integer id = emailIndex.get(email);
        return id==null ? Optional.empty() : Optional.ofNullable(data.get(id));
    }
    public void save(Student s){
        data.put(s.getStudentId(), s);
        emailIndex.put(s.getEmail(), s.getStudentId());
    }
    public java.util.List<Student> findAll(){ return new ArrayList<>(data.values()); }
}