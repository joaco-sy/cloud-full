package ar.com.jconte.repartija.model.manager.Transfer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ar.com.jconte.repartija.model.manager.balance.Balance;
import ar.com.jconte.repartija.model.manager.balance.Balances;
import org.junit.jupiter.api.Test;

public class BalancesTest {

    @Test
    public void test00TestFirstSort() {
        double[] saldosVector = {178.125, 78.125, -171.875, -171.875, -71.875, 328.125, -121.875, -46.875};
        Balances balances = new Balances();
        for (int i = 0; i < saldosVector.length; i++) {
            balances.add(new Balance(i, saldosVector[i]));
        }
        balances.sort();
        assertEquals(-171.875, balances.getFirstBalance());
        assertEquals(328.125, balances.getLastBalance());
    }

    @Test
    public void test01TestSecondSort() {
        double[] saldosVector = {178.125, 78.125, -171.875, -171.875, -71.875, 328.125, -121.875, -46.875};
        Balances balances = new Balances();
        for (int i = 0; i < saldosVector.length; i++) {
            balances.add(new Balance(i, saldosVector[i]));
        }
        balances.sort();
        balances.setFirstBalance(0);
        balances.setLastBalance(328.125 - 171.875);
        balances.sort();
        assertEquals(-171.875, balances.getFirstBalance());
        assertEquals(178.125, balances.getLastBalance());
    }
}
