package patterns.abstractFactory;

public class MySqlCommand implements DbCommand {
    @Override public void execute(String sql) {
        System.out.println("MySQL: execute -> " + sql);
    }
}