package patterns.factory;

public class BusinessTaxiApp extends TaxiApp {
    @Override
    protected Ride createRide() {
        return new BusinessRide();
    }
}
