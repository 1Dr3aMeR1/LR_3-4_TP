package patterns.factory;

public class EconomyTaxiApp extends TaxiApp {
    @Override
    protected Ride createRide() {
        return new EconomyRide();
    }
}
