package ar.com.jconte.repartija.model.manager.balance;

public class Balance {

    Integer userId;
    double amount;

    public Balance(Integer userId, double amount) {
        this.userId = userId;
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Integer getUserId() {
        return userId;
    }
}
