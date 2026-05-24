package LSP;

import java.math.BigDecimal;

public class Pizza extends Product {
    public Pizza(String name, BigDecimal price) {
        super(name, price);
    }

    @Override
    public String describe() {
        return "Pizza: " + super.describe();
    }
}
