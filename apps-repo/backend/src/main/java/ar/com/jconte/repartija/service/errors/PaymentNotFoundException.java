package ar.com.jconte.repartija.service.errors;

import ar.com.jconte.repartija.utils.Messages;

public class PaymentNotFoundException extends IllegalArgumentException {
    public PaymentNotFoundException() {
        super(Messages.PAYMENT_NOT_FOUND);
    }
}
