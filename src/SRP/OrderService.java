package SRP;

import java.util.List;
import java.util.UUID;

public class OrderService {
    private OrderRepository orderRepository;

    public Order createOrder(String orderName, List<Product> products) {
        return new Order(orderName, UUID.randomUUID(), products);
    }
}
