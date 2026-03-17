package ar.com.jconte.repartija.service.errors;

import ar.com.jconte.repartija.utils.Messages;

public class UserNotFoundException extends IllegalArgumentException {
    public UserNotFoundException() {
        super(Messages.USER_NOT_FOUND);
    }
}
