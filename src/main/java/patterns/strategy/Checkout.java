package patterns.strategy;

public class Checkout {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void pay(int amount) {
        if (strategy == null) throw new IllegalStateException("Стратегия не выбрана");
        strategy.pay(amount);
    }
}