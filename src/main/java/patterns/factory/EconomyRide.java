package patterns.factory;

public class EconomyRide implements Ride {
    @Override public String getTariffName() { return "Economy"; }
    @Override public int estimatePrice(int km) { return 60 + 20 * km; }
    @Override public void start() { System.out.println("Вызвано такси эканом"); }
}
