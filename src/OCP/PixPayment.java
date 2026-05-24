
import java.math.BigDecimal;

public class PixPayment implements PaymentMethod {

    @Override
    public void pay(BigDecimal value) {
        try {
            System.out.println("Escaneando Qrcode PIX...");
            Thread.sleep(3000);
            System.out.println("Qrcode pago com sucesso!\n");
        } catch (Exception e) {
        }
    }


}
