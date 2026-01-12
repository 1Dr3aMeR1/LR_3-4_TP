package patterns.abstractFactory;

public class DbClient {
    private final DbConnection connection;
    private final DbCommand command;
    private final DbTransaction transaction;

    public DbClient(DbFactory factory) {
        this.connection = factory.createConnection();
        this.command = factory.createCommand();
        this.transaction = factory.createTransaction();
    }

    public void runBusinessOperation() {
        connection.connect();

        transaction.begin();
        try {
            command.execute("SELECT * FROM users;");
            command.execute("UPDATE users SET active = true WHERE id = 1;");
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        } finally {
            connection.disconnect();
        }
    }
}