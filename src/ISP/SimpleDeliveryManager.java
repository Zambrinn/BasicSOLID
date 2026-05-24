package ISP;

public class SimpleDeliveryManager implements DeliveryManager {
    @Override
    public void dispatch(String orderId) {
        System.out.println("Entrega enviada para pedido: " + orderId);
    }
}