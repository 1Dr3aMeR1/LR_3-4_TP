package patterns.abstractFactory;

public class PostgresCommand implements DbCommand {
    @Override public void execute(String sql) {
        System.out.println("PostgreSQL: execute -> " + sql);
    }
}