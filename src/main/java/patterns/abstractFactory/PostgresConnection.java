package patterns.abstractFactory;

public class PostgresConnection implements DbConnection {
    @Override public void connect() { System.out.println("PostgreSQL: connecting..."); }
    @Override public void disconnect() { System.out.println("PostgreSQL: disconnecting..."); }
    @Override public String getInfo() { return "PostgreSQL connection"; }
}