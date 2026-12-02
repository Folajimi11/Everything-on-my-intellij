public class USSD implements PaymentStrategy{

    @Override
    public void pay(int amount){
        System.out.println("paid #" + amount + " using USSD");
    }
}
