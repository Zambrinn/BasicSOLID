package ISP;

public class SimpleOrderManager implements OrderManager {
    @Override
    public void placeOrder(String orderName) {
        System.out.println("Pedido criado: " + orderName);
    }
}