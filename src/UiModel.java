import javax.swing.*;
//модель данных
public class UiModel {
    //список заказов кухни
    public static DefaultListModel<String> orders = new DefaultListModel<>();
    public static void addOrder(String text) {
        SwingUtilities.invokeLater(() -> orders.addElement(text));
    }

    //список логов
    public static DefaultListModel<String> logs = new DefaultListModel<>();
    public static void addLog(String text) {
        SwingUtilities.invokeLater(() -> {
            logs.addElement(text);
            if (logs.size() > 200) {
                logs.remove(0);
            }
        });
    }
}
