package patterns.abstractFactory;

public interface DbCommand {
    void execute(String sql);
}