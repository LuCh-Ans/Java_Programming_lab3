import java.util.concurrent.*;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
//кухня ресторана
public class Kitchen {
    //очередь заказов на кухне для поваров
    private final BlockingQueue<Order> ordersQueue = new LinkedBlockingQueue<>();
    //пул потоков поваров
    private final ExecutorService cooksPool;

    public Kitchen(int cooksCount) {
        //ограниченный пул поваров для ситуации, когда заказов больше, чем ресурсов кухни
        this.cooksPool = Executors.newFixedThreadPool(cooksCount);
    }

    //официант относит заказ на кухню
    public void submitToKitchen(Order order) throws InterruptedException {
        ordersQueue.put(order);
        UiModel.addOrder("Заказ " + order.getId() + " (" + order.getDish() + ")");
        Log.log("Заказ " + order.getId() + " поступил на кухню");
    }

    //официант забирает заказ из очереди
    public Order takeOrder() throws InterruptedException {
        return ordersQueue.take();
    }

    //приготовление заказа поваром
    public Order cook(Order order) throws Exception {
        //отправка задачи повару
        Future<Order> future = cooksPool.submit(() -> {
            Log.log("Повар готовит заказ " + order.getId());
            //имитация приготовления
            Thread.sleep(order.getCookingTimeMs());
            Log.log("Заказ " + order.getId() + " готов");
            return order;
        });
        //официант ждет, пока повар закончит
        return future.get();
    }
}
