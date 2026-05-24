package LSP;

import java.math.BigDecimal;

public class Hamburguer extends Product {
    public Hamburguer(String name, BigDecimal price) {
        super(name, price);
    }

    @Override
    public String describe() {
        return "Hamburguer: " + super.describe();
    }
}
