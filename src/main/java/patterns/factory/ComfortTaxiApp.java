package patterns.factory;

public class ComfortTaxiApp extends TaxiApp {
    @Override
    protected Ride createRide() {
        return new ComfortRide();
    }
}


