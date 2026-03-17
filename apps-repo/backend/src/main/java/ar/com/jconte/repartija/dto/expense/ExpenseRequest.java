package ar.com.jconte.repartija.dto.expense;

import ar.com.jconte.repartija.dto.payment.PaymentRequest;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public class ExpenseRequest {
    @NotEmpty
    @Size(min = 3, max = 50)
    private String name;

    private List<Integer> debtorIds;

    private List<PaymentRequest> payments;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Integer> getDebtorIds() {
        return debtorIds;
    }

    public void setDebtorIds(List<Integer> debtorIds) {
        this.debtorIds = debtorIds;
    }

    public List<PaymentRequest> getPayments() {
        return payments;
    }

    public void setPayments(List<PaymentRequest> payments) {
        this.payments = payments;
    }
}
