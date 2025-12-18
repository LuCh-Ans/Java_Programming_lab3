import java.util.concurrent.BlockingQueue;
//официант
public class Waiter implements Runnable {
    private final int id;
    private final Kitchen kitchen;
    private final BlockingQueue<Order> pendingOrders;

    public Waiter(int id, Kitchen kitchen, BlockingQueue<Order> pendingOrders) {
        this.id = id;
        this.kitchen = kitchen;
        this.pendingOrders = pendingOrders;
    }

    @Override
    public void run() {
        try {
            while (true) {
                //берет заказ от клиента
                Order order = pendingOrders.take();
                Log.log("Официант " + id + " принял заказ " + order.getId() + " от клиента");

                //относит на кухню
                kitchen.submitToKitchen(order);

                //официант ждёт повара
                Order ready = kitchen.cook(order);

                //доставка блюда клиенту
                Log.log("Официант " + id + " отнёс заказ " + ready.getId() + " клиенту");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
