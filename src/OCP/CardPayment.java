
import java.math.BigDecimal;

public class CardPayment implements PaymentMethod {
    @Override
    public void pay(BigDecimal value) {
        System.out.println("Pagamento no cartão à vista no valor de: R$ " + value + " realizado com sucesso!\n");
    }
}
