
import java.math.BigDecimal;

public class MoneyPayment implements PaymentMethod {

    @Override
    public void pay(BigDecimal value) {
        try {
            System.out.println("Pagamento à vista com valor de: R$ " + "...\n");
            Thread.sleep(3000);
            System.out.println("Realizado com sucesso!");
        } catch (Exception e) {
        }
        
    }
    

}
