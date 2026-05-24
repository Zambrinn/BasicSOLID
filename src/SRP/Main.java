package SRP;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderPrinter printer = new OrderPrinter();
        OrderRepository orderRepository = new OrderRepository();
 
        Product pizza = new Product("Pizza", new BigDecimal("39.90"), List.of("Massa", "Queijo"));
        Order order = new Order("Pizza Thiago", java.util.UUID.randomUUID(), List.of(pizza));

        orderRepository.saveOrder(order);
        printer.print(order);
    }
}