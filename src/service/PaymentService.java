package service;

import model.Payment;

public class PaymentService {

public boolean processPayment(
        Payment payment
) {

        /*
            Assume external payment gateway call.
         */
    
    payment.markSuccess();
    
    return true;
}
}