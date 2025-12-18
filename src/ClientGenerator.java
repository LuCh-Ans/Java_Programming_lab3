import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
//генерация клиентов
public class ClientGenerator implements Runnable {
    //меню
    private static final String[] DISHES = {
            "Пицца", "Тартар", "Паста", "Жульен", "Стейк"
    };
    //очередь к официантам
    private final BlockingQueue<Order> pendingOrders;
    //счетчик заказов
    private final AtomicInteger orderId = new AtomicInteger();
    private final Random random = new Random();

    public ClientGenerator(BlockingQueue<Order> pendingOrders) {
        this.pendingOrders = pendingOrders;
    }

    @Override
    public void run() {
        try {
            //клиенты приходят бесконечно
            while (true) {
                int id = orderId.incrementAndGet();
                String dish = DISHES[random.nextInt(DISHES.length)];
                int cookTime = 1000 + random.nextInt(3000);
                Order order = new Order(id, dish, cookTime);
                pendingOrders.put(order);
                Log.log("Клиент сделал заказ " + id + " (" + dish + ")");
                Thread.sleep(700);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
