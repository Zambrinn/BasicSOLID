package SRP;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class Product {
    private String productName;
    private BigDecimal productValue = BigDecimal.ZERO;
    private List<String> products;
    
    public Product(String productName, BigDecimal productValue, List<String> products) {
        this.productName = productName;
        this.productValue = productValue;
        this.products = products;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public List<String> getProducts() {
        return products;
    }

    public void setProducts(List<String> products) {
        this.products = products;
    }

    public BigDecimal getProductValue() {
        return productValue;
    }

    public void setProductValue(BigDecimal productValue) {
        if (productValue == null) {
            throw new IllegalArgumentException("O valor do produto não pode ser nulo");
        }
        this.productValue = productValue.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        String ingredientes = String.join(", ", products);
        return productName + " - R$ " + productValue + " (" + ingredientes + ")";
    }
}