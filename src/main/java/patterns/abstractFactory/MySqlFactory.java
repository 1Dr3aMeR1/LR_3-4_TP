package patterns.abstractFactory;

public class MySqlFactory implements DbFactory {
    @Override public DbConnection createConnection() { return new MySqlConnection(); }
    @Override public DbCommand createCommand() { return new MySqlCommand(); }
    @Override public DbTransaction createTransaction() { return new MySqlTransaction(); }
}