public class Payment {

    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }
    public void makePayment(int amount){
        if(strategy == null){
            throw new IllegalArgumentException("Select-a-payment-method");
        }
        else{
            strategy.pay(amount);
        }
    }
}
