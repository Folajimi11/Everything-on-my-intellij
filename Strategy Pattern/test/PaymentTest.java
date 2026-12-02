import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentTest {

    Payment payment;
    @BeforeEach
    public void setUp(){
        payment = new Payment();
    }
    
    @Test
    public void testThatICanWithdrawUsingBankTransfer(){
        payment.setStrategy(new BankTransfer());
        payment.makePayment(2_000);
    }

    @Test
    public void testThatICanMakePaymentUsingCardPayment(){
        payment.setStrategy(new CardPayment());
        payment.makePayment(4_000);
    }

    
}