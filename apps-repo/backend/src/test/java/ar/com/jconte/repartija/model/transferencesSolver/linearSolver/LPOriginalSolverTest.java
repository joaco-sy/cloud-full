package ar.com.jconte.repartija.model.transferencesSolver.linearSolver;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ar.com.jconte.repartija.model.manager.balance.Balance;
import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import java.util.ArrayList;
import java.util.HashMap;
import org.junit.jupiter.api.Test;

public class LPOriginalSolverTest {

    @Test
    public void test00TestLPO() {
        double[] saldosVector = {178.125, 78.125, -171.875, -171.875, -71.875, 328.125, -121.875, -46.875};

        HashMap<Integer, ArrayList<Transfer>> transfers = new HashMap<>();
        Balances balances = new Balances();

        for (int i = 0; i < saldosVector.length; i++) {
            balances.add(new Balance(i, saldosVector[i]));
            transfers.put(i, new ArrayList<>());
        }

        LPOriginalSolver lpo = new LPOriginalSolver(transfers, balances);
        lpo.calcular();

        assertEquals(7, lpo.getValue(), "0");
        assertEquals(93.75, transfers.get(2).get(0).getAmount(), "1");
        assertEquals(78.125, transfers.get(2).get(1).getAmount(), "2");
        assertEquals(12.5, transfers.get(3).get(0).getAmount(), "3");
        assertEquals(159.375, transfers.get(3).get(1).getAmount(), "4");
        assertEquals(71.875, transfers.get(4).get(0).getAmount(), "5");
        assertEquals(121.875, transfers.get(6).get(0).getAmount(), "6");
        assertEquals(46.875, transfers.get(7).get(0).getAmount(), "7");
    }
}
