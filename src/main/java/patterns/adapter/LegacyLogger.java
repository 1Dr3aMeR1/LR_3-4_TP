package patterns.adapter;

public class LegacyLogger {
    public void write(String message) {
        System.out.println("СТАРЫЙ ЛОГГЕР: " + message);
    }
}