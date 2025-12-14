import javax.swing.*;
import java.awt.*;
//графический интерфейс
public class Ui extends JFrame {

    public Ui() {
        setTitle("Restaurant – Multithreading Demo");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 2));
        Color pinkBg = new Color(255, 228, 235);
        Color pinkBorder = new Color(255, 105, 180);


        //отображение очереди заказов
        JList<String> ordersList = new JList<>(UiModel.orders);
        JScrollPane ordersPane = new JScrollPane(ordersList);
        ordersPane.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(pinkBorder, 2), "Очередь заказов кухни"));

        //отображение логов
        JList<String> logsList = new JList<>(UiModel.logs);
        logsList.setBackground(new Color(255, 228, 235));
        JScrollPane logsPane = new JScrollPane(logsList);
        logsPane.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(pinkBorder, 2), "Логи работы потоков"));

        add(ordersPane);
        add(logsPane);
        setVisible(true);
    }
}
