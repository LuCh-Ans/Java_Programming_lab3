//потокобезопасный логгер
public class Log {
    //synchronized гарантирует отсутствие гонок при логировании
    public static synchronized void log(String message) {
        String text = String.format(
                "[%s] (%s) %s",
                java.time.LocalTime.now().withNano(0),
                Thread.currentThread().getName(),
                message
        );

        System.out.println(text);
        UiModel.addLog(text);
    }
}
