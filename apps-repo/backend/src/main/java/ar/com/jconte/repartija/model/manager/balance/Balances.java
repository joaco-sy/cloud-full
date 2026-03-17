package ar.com.jconte.repartija.model.manager.balance;

import static java.lang.Math.*;

import java.util.ArrayList;
import java.util.Comparator;

public class Balances extends ArrayList<Balance> {

    public double getFirstBalance() {
        return get(0).getAmount();
    }

    public double getLastBalance() {
        return get(size() - 1).getAmount();
    }

    public void setFirstBalance(double value) {
        get(0).setAmount(value);
    }

    public void setLastBalance(double value) {
        get(size() - 1).setAmount(value);
    }

    public void sort() {
        this.sort(Comparator.comparingDouble(Balance::getAmount));
    }

    public double getMax() {
        return this.stream().mapToDouble(Balance::getAmount).max().orElse(0.0);
    }

    public Integer getFirstID() {
        return get(0).getUserId();
    }

    public Integer getLastID() {
        return get(size() - 1).getUserId();
    }

    public double getAbsMin() {
        return min(abs(getFirstBalance()), getLastBalance());
    }
}
