package patterns.abstractFactory;

public interface DbTransaction {
    void begin();
    void commit();
    void rollback();
}