//официант
public class Waiter implements Runnable {
    private final int id;
    private final Kitchen kitchen;

    public Waiter(int id, Kitchen kitchen) {
        this.id = id;
        this.kitchen = kitchen;
    }

    @Override
    public void run() {
        try {
            while (true) {
                //берет заказ из очереди
                Order order = kitchen.takeOrder();
                Log.log("Официант " + id + " принял заказ " + order.getId());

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
