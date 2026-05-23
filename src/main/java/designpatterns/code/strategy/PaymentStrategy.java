package designpatterns.code.strategy;

// The Strategy interface. Every payment mode implements this.
public interface PaymentStrategy {
    void pay(double amount);
}
