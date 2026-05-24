package DIP;

public class EmailNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Email enviado: " + message);
    }
}