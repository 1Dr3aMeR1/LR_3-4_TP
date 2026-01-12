package patterns.abstractFactory;

public interface DbFactory {
    DbConnection createConnection();
    DbCommand createCommand();
    DbTransaction createTransaction();
}