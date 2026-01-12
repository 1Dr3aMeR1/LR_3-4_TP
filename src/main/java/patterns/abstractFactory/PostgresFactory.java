package patterns.abstractFactory;

public class PostgresFactory implements DbFactory {
    @Override public DbConnection createConnection() { return new PostgresConnection(); }
    @Override public DbCommand createCommand() { return new PostgresCommand(); }
    @Override public DbTransaction createTransaction() { return new PostgresTransaction(); }
}