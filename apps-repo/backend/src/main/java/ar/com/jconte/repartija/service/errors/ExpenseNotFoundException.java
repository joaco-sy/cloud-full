package ar.com.jconte.repartija.service.errors;

import ar.com.jconte.repartija.utils.Messages;

public class ExpenseNotFoundException extends IllegalArgumentException {
    public ExpenseNotFoundException() {
        super(Messages.EXPENSE_NOT_FOUND);
    }
}
