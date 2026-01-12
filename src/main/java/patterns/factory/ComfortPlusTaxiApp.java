package patterns.factory;

public class ComfortPlusTaxiApp extends TaxiApp {
    @Override
    protected Ride createRide() {
        return new ComfortPlusRide();
    }
}
