package ar.com.jconte.repartija.model.manager.group.payment;

import ar.com.jconte.repartija.utils.Messages;

public class DuplicateCreditorPaymentException extends RuntimeException {
    public DuplicateCreditorPaymentException() {
        super(Messages.DUPLICATE_CREDITOR_PAYMENT);
    }
}
