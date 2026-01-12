package patterns.factory;

public abstract class TaxiApp {

    public Ride orderRide(int km) {
        Ride ride = createRide();

        System.out.println("Tariff: " + ride.getTariffName());
        System.out.println("Estimated price for " + km + " km: " + ride.estimatePrice(km));

        ride.start();
        return ride;
    }

    protected abstract Ride createRide();
}
