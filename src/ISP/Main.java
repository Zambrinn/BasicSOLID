package ISP;

public class Main {
    public static void main(String[] args) {
        OrderManager orders = new SimpleOrderManager();
        DeliveryManager delivery = new SimpleDeliveryManager();
        ReportGenerator reports = new SimpleReportService();
        Notifier notifier = new EmailNotifier();

        orders.placeOrder("Pedido 001");
        delivery.dispatch("001");
        reports.generateDailyReport();
        notifier.send("Pedido 001 pronto");
    }
}