package model;

import enums.PaymentStatus;

public class Payment {

private Long id;

private Integer amount;

private PaymentStatus paymentStatus;

public Payment(Long id,
               Integer amount) {
    
    this.id = id;
    this.amount = amount;
    
    this.paymentStatus = PaymentStatus.PENDING;
}

public void markSuccess() {
    
    paymentStatus = PaymentStatus.SUCCESS;
}

public void markFailed() {
    
    paymentStatus = PaymentStatus.FAILED;
}

public PaymentStatus getPaymentStatus() {
    return paymentStatus;
}
}