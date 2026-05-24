package ISP;

public class SimpleReportService implements ReportGenerator {
    @Override
    public void generateDailyReport() {
        System.out.println("Relatorio diario gerado");
    }
}