package DIP;

public class WhatsAppNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("WhatsApp enviado: " + message);
    }
}