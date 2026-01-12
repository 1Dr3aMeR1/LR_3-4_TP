package patterns.chain;

public class SupportRequest {
    public enum Level { LOW, MEDIUM, HIGH }

    private final Level level;
    private final String message;

    public SupportRequest(Level level, String message) {
        this.level = level;
        this.message = message;
    }

    public Level getLevel() { return level; }
    public String getMessage() { return message; }
}