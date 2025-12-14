import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
//генерация клиентов
public class ClientGenerator implements Runnable {
    //меню
    private static final String[] DISHES = {
            "Пицца", "Тартар", "Паста", "Жульен", "Стейк"
    };
    //ссылка на кухню
    private final Kitchen kitchen;
    //счетчик заказов
    private final AtomicInteger orderId = new AtomicInteger();
    private final Random random = new Random();

    public ClientGenerator(Kitchen kitchen) {
        this.kitchen = kitchen;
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
                kitchen.addOrder(order);
                Log.log("Клиент сделал заказ " + id + " (" + dish + ")");
                Thread.sleep(700);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
