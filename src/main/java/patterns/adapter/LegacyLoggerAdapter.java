package patterns.adapter;

public class LegacyLoggerAdapter implements JsonLogger {
    private final LegacyLogger legacyLogger;

    public LegacyLoggerAdapter(LegacyLogger legacyLogger) {
        this.legacyLogger = legacyLogger;
    }

    @Override
    public void logJson(String json) {
        legacyLogger.write(json);
    }
}