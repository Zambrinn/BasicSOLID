package SRP;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class Order {
    private String orderName;
    private UUID orderId;
    private List<Product> products;

    public Order(String orderName, UUID orderId, List<Product> products) {
        this.orderName = orderName;
        this.orderId = orderId;
        this.products = products;
    }

    public String getOrderName() {
        return orderName;
    }
    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }
    
    public UUID getOrderId() {
        return orderId;
    }
    public void setOrderId(UUID orderId) {
        this.orderId = orderId;
    }
    public List<Product> getProducts() {
        return products;
    }
    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public BigDecimal getTotalValue() {
        if (products == null || products.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return products.stream()
            .map(Product::getProductValue)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
