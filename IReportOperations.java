package cafeteria;
import java.time.LocalDate;
public interface IReportOperations {
    String generateDailySalesReport(LocalDate date);
    String generateWeeklyPointsReport(LocalDate startDate, LocalDate endDate);
}