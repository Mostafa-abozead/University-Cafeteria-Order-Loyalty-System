package cafeteria;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class AuthenticationService implements IAuthenticationOperations {
    private final StudentRepository repo;
    private final Map<String, String> credentials = new HashMap<>(); // username->password
    private final Map<String, Integer> userToStudentId = new HashMap<>(); // username->studentId

    public AuthenticationService(StudentRepository repo){ this.repo = repo; }

    public Optional<Student> login(String email, String password) {
        // Find the student in the repository by their email
        Optional<Student> studentOpt = repo.findByEmail(email);

        // If the student exists and their password matches, return the Optional<Student>
        if (studentOpt.isPresent() && studentOpt.get().getPassword().equals(password)) {
            return studentOpt;
        }

        // Otherwise, return an empty optional to signify login failure
        return Optional.empty();
    }

    @SuppressWarnings("unchecked")
    public boolean register(Map<String, Object> studentData){
        try {
            int id = ((Number)studentData.getOrDefault("studentId", 0)).intValue();
            String name = (String)studentData.getOrDefault("name", "Student");
            String email = (String)studentData.getOrDefault("email", "no@mail.com");
            String phone = (String)studentData.getOrDefault("phone", "000");
            String username = (String)studentData.getOrDefault("username", email);
            String password = (String)studentData.getOrDefault("password", "1234");

            Student s = new Student(id, name, email, phone,password, LocalDate.now());
            repo.save(s);
            credentials.put(username, password);
            userToStudentId.put(username, id);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    public boolean resetPassword(String email){
        Optional<Student> s = repo.findByEmail(email);
        if(s.isEmpty()) return false;
        // naive reset: username=email, set password to "reset123"
        credentials.put(email, "reset123");
        return true;
    }

    public Integer getStudentIdByUsername(String username){
        return userToStudentId.get(username);
    }
}