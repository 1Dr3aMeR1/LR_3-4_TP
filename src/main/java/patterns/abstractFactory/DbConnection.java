package patterns.abstractFactory;

public interface DbConnection {
    void connect();
    void disconnect();
    String getInfo();
}