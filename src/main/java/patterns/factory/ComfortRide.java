package patterns.factory;

public class ComfortRide implements Ride {
    @Override public String getTariffName() { return "Comfort"; }
    @Override public int estimatePrice(int km) { return 120 + 35 * km; }
    @Override public void start() { System.out.println("Вызвано такси камфорт"); }
}
