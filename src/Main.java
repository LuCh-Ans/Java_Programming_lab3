import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        //запуск ui
        SwingUtilities.invokeLater(Ui::new);

        //создание кухни с тремя поварами
        Kitchen kitchen = new Kitchen(3);
        //официанты - отдельные потоки
        Thread waiter1 = new Thread(new Waiter(1, kitchen), "Waiter1");
        Thread waiter2 = new Thread(new Waiter(2, kitchen), "Waiter2");
        //поток клиентов
        Thread clients = new Thread(new ClientGenerator(kitchen), "Clients");

        waiter1.start();
        waiter2.start();
        clients.start();
    }
}
