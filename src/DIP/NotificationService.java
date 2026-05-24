package DIP;

public class NotificationService {
    private final Notifier notifier;

    public NotificationService(Notifier notifier) {
        this.notifier = notifier;
    }

    public void sendOrderReady(String orderName) {
        notifier.send("Pedido pronto: " + orderName);
    }
}