import java.math.BigDecimal;

public interface PaymentMethod {
    void pay(BigDecimal value);
}
