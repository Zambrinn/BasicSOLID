package SRP;

public class OrderRepository {
    public void saveOrder(Order order) {
        System.out.println("Pedido salvo: " + order.getOrderName() + " (" + order.getOrderId() + ")");
    }
}
