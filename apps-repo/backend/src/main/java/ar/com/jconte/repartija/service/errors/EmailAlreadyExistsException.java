package ar.com.jconte.repartija.service.errors;

import ar.com.jconte.repartija.utils.Messages;

public class EmailAlreadyExistsException extends IllegalArgumentException {
    public EmailAlreadyExistsException() {
        super(Messages.EMAIL_ALREADY_EXISTS);
    }
}
