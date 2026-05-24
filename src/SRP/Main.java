package SRP;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderPrinter printer = new OrderPrinter();
        OrderRepository orderRepository = new OrderRepository();
 
        Product pizza = new Product("Celular Iphone 17", new BigDecimal("6999.90"), List.of("Celular", "Carregador", "Fone"));
        Order order = new Order("Telefone Thiago", java.util.UUID.randomUUID(), List.of(pizza));

        orderRepository.saveOrder(order);
        printer.print(order);
    }
}