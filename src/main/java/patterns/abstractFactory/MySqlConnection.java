package patterns.abstractFactory;

public class MySqlConnection implements DbConnection {
    @Override public void connect() { System.out.println("MySQL: connecting..."); }
    @Override public void disconnect() { System.out.println("MySQL: disconnecting..."); }
    @Override public String getInfo() { return "MySQL connection"; }
}