package LSP;

import java.math.BigDecimal;

public class Bebida extends Product {
    public Bebida(String name, BigDecimal price) {
        super(name, price);
    }

    @Override
    public String describe() {
        return "Bebida: " + super.describe();
    }
}