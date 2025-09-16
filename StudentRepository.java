package cafeteria;
import java.util.*;
public interface StudentRepository {
    Optional<Student> findById(int id);
    Optional<Student> findByEmail(String email);
    void save(Student s);
    java.util.List<Student> findAll();
}