import javax.swing.SwingUtilities;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Main {

    public static void main(String[] args) {
        //запуск ui
        SwingUtilities.invokeLater(Ui::new);

        //очередь заказов от клиентов (к официантам)
        BlockingQueue<Order> pendingOrders = new LinkedBlockingQueue<>();
        //создание кухни с тремя поварами
        Kitchen kitchen = new Kitchen(3);
        //официанты - отдельные потоки
        Thread waiter1 = new Thread(new Waiter(1, kitchen, pendingOrders), "Waiter-1");
        Thread waiter2 = new Thread(new Waiter(2, kitchen, pendingOrders), "Waiter-2");
        Thread clients = new Thread(new ClientGenerator(pendingOrders), "Clients");

        waiter1.start();
        waiter2.start();
        clients.start();
    }
}
