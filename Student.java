package cafeteria;
import java.time.LocalDate;
public class Student {
    private int studentId;
    private String name;
    private String email;
    private String phoneNumber;
    private String password;
    private int pointsBalance;
    private LocalDate registrationDate;

    public Student(int studentId, String name, String email, String phoneNumber, String password, LocalDate registrationDate) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.registrationDate = registrationDate;
        this.pointsBalance = 0;
    }
    public String getPassword() {
        return password;
    }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public int getPointsBalance() { return pointsBalance; }
    public void setPointsBalance(int pointsBalance) { this.pointsBalance = pointsBalance; }
    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }

    public void addPoints(int points) { this.pointsBalance += points; }
    public boolean deductPoints(int points) {
        if(points > pointsBalance) return false;
        pointsBalance -= points;
        return true;
    }
}