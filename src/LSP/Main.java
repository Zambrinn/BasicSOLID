package LSP;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> items = List.of(
        new Pizza("Calabresa", new BigDecimal("45.00")),
        new Hamburguer("Da Casa", new BigDecimal("28.50")),
        new Bebida("Refri", new BigDecimal("8.00"))
        );
        
        BigDecimal total = BigDecimal.ZERO;
        for (Product p : items) {
            System.out.println(p.describe());
            total = total.add(p.getPrice());
        }
        System.out.println("Total: R$ " + total);
    }

}
