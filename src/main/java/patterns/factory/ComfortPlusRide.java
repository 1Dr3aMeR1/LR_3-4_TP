package patterns.factory;

public class ComfortPlusRide implements Ride {
    @Override public String getTariffName() { return "Comfort+"; }
    @Override public int estimatePrice(int km) { return 180 + 45 * km; }
    @Override public void start() { System.out.println("Вызвано такси камфорт+"); }
}
