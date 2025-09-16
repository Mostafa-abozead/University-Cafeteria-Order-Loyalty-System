package cafeteria;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class ReportGenerator implements IReportOperations {
    private final OrderRepository oRepo;
    private final StudentRepository sRepo;

    public ReportGenerator(OrderRepository oRepo, StudentRepository sRepo){
        this.oRepo = oRepo; this.sRepo = sRepo;
    }

    public String generateDailySalesReport(LocalDate date){
        var list = oRepo.findAll().stream()
                .filter(o -> o.getOrderDate().toLocalDate().equals(date))
                .collect(Collectors.toList());
        double revenue = list.stream().mapToDouble(Order::getPayableTotal).sum();
        long count = list.size();
        return "Daily Sales (" + date + "): orders=" + count + ", revenue=" + revenue;
    }

    public String generateWeeklyPointsReport(LocalDate startDate, LocalDate endDate){
        // Simple aggregate based on orders in range: total payable totals rounded = points earned
        var inRange = oRepo.findAll().stream().filter(o -> {
            var d = o.getOrderDate().toLocalDate();
            return (d.isEqual(startDate) || d.isAfter(startDate)) && (d.isEqual(endDate) || d.isBefore(endDate));
        }).collect(Collectors.toList());
        int points = (int)Math.round(inRange.stream().mapToDouble(Order::getPayableTotal).sum());
        return "Weekly Points (" + startDate + " to " + endDate + "): earned=" + points + ", students=" + sRepo.findAll().size();
    }
}