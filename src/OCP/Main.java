import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        PaymentMethod card = new CardPayment();
        PaymentMethod pix = new PixPayment();
        PaymentMethod money = new MoneyPayment();

        System.out.println("Pagamento cartao:");
        card.pay(new BigDecimal("89.90"));

        System.out.println("Pagamento PIX:");
        pix.pay(new BigDecimal("42.50"));

        System.out.println("Pagamento dinheiro:");
        money.pay(new BigDecimal("20.00"));
    }
}