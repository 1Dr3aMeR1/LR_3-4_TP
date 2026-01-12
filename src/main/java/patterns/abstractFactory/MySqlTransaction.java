package patterns.abstractFactory;

public class MySqlTransaction implements DbTransaction {
    @Override public void begin() { System.out.println("MySQL: START TRANSACTION"); }
    @Override public void commit() { System.out.println("MySQL: COMMIT"); }
    @Override public void rollback() { System.out.println("MySQL: ROLLBACK"); }
}