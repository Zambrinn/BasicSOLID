package SRP;

import java.math.BigDecimal;

public class OrderPrinter {
    public void print(Order order) {
        StringBuilder productsBuilder = new StringBuilder();
        for (Product product : order.getProducts()) {
            if (!productsBuilder.isEmpty()) {
                productsBuilder.append("\n ");
            } else {
                productsBuilder.append("- ");
            }
            productsBuilder.append(product.toString());
        }
        String products = productsBuilder.toString();
        
        BigDecimal total = order.getTotalValue();

        System.out.println("Produtos:\n" + products);
        System.out.println("Total: " + " R$: " + total);
    }    
}
