package ar.com.jconte.repartija.service.errors;

import ar.com.jconte.repartija.utils.Messages;

public class GroupNotFoundException extends IllegalArgumentException {
    public GroupNotFoundException() {
        super(Messages.GROUP_NOT_FOUND);
    }
}
