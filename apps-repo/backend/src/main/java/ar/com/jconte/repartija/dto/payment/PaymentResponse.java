package ar.com.jconte.repartija.dto.payment;

import java.time.LocalDateTime;

public class PaymentResponse {
    private Integer id;
    private Double amount;
    private Integer creditorId;
    private Integer expenseId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public PaymentResponse(Integer id, Double amount, Integer creditorId, Integer expenseId, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.amount = amount;
        this.creditorId = creditorId;
        this.expenseId = expenseId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Integer getId() {
        return id;
    }

    public Double getAmount() {
        return amount;
    }

    public Integer getCreditorId() {
        return creditorId;
    }

    public Integer getExpenseId() {
        return expenseId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
