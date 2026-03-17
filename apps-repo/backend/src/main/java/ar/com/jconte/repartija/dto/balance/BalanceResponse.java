package ar.com.jconte.repartija.dto.balance;

public class BalanceResponse {
    private Integer userId;
    private Double amount;

    public BalanceResponse(Integer userId, Double amount) {
        this.userId = userId;
        this.amount = amount;
    }
    public Double getAmount() {
        return amount;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }
}
