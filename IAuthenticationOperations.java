package cafeteria;
import java.util.Map;
import java.util.Optional;
public interface IAuthenticationOperations {
    Optional<Student> login(String username, String password);
    boolean register(Map<String, Object> studentData);
    boolean resetPassword(String email);
}