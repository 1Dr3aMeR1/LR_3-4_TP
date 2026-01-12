package patterns.factory;

public class BusinessRide implements Ride {
    @Override public String getTariffName() { return "Business"; }
    @Override public int estimatePrice(int km) { return 350 + 80 * km; }
    @Override public void start() { System.out.println("Вызвано такси бизнес"); }
}
