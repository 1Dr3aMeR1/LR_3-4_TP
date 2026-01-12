package patterns.abstractFactory;

public class PostgresTransaction implements DbTransaction {
    @Override public void begin() { System.out.println("PostgreSQL: BEGIN"); }
    @Override public void commit() { System.out.println("PostgreSQL: COMMIT"); }
    @Override public void rollback() { System.out.println("PostgreSQL: ROLLBACK"); }
}