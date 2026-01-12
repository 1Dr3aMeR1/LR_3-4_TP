package patterns.factory;

public interface Ride {
    String getTariffName();
    int estimatePrice(int km);
    void start();
}
