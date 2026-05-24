package DIP;

public class Main {
    public static void main(String[] args) {
        NotificationService emailService = new NotificationService(new EmailNotifier());
        NotificationService smsService = new NotificationService(new SmsNotifier());
        NotificationService whatsappService = new NotificationService(new WhatsAppNotifier());

        emailService.sendOrderReady("Pedido 002");
        smsService.sendOrderReady("Pedido 003");
        whatsappService.sendOrderReady("Pedido 004");
    }
}