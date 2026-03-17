package ar.com.jconte.repartija.model.transferencesSolver.linearSolver;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ar.com.jconte.repartija.model.manager.balance.Balance;
import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import java.util.ArrayList;
import java.util.HashMap;
import org.junit.jupiter.api.Test;

public class LPRangeSolverTest {

    @Test
    public void test00TestLPRrango0() {

        double[] saldosVector = {178.125, 78.125, -171.875, -171.875, -71.875, 328.125, -121.875, -46.875};

        HashMap<Integer, ArrayList<Transfer>> transfers = new HashMap<>();
        Balances balances = new Balances();

        for (int i = 0; i < saldosVector.length; i++) {
            balances.add(new Balance(i, saldosVector[i]));
            transfers.put(i, new ArrayList<>());
        }

        LPRangeSolver lpr = new LPRangeSolver(transfers, balances, 0);
        lpr.calcular();

        assertEquals(7, lpr.getValue());
    }

    @Test
    public void test01TestLPRrangoA() {

        double[] saldosVector = {178.125, 78.125, -171.875, -171.875, -71.875, 328.125, -121.875, -46.875};

        HashMap<Integer, ArrayList<Transfer>> transfers = new HashMap<>();
        Balances balances = new Balances();

        for (int i = 0; i < saldosVector.length; i++) {
            balances.add(new Balance(i, saldosVector[i]));
            transfers.put(i, new ArrayList<>());
        }

        LPRangeSolver lpr = new LPRangeSolver(transfers, balances, 40);
        lpr.calcular();

        assertEquals(5, lpr.getValue());
    }

    @Test
    public void test02TestLPRrangoB() {

        double[] saldosVector = {178.125, 78.125, -171.875, -171.875, -71.875, 328.125, -121.875, -46.875};

        HashMap<Integer, ArrayList<Transfer>> transfers = new HashMap<>();
        Balances balances = new Balances();

        for (int i = 0; i < saldosVector.length; i++) {
            balances.add(new Balance(i, saldosVector[i]));
            transfers.put(i, new ArrayList<>());
        }

        LPRangeSolver lpr = new LPRangeSolver(transfers, balances, 60);
        lpr.calcular();

        assertEquals(4, lpr.getValue());
    }

    @Test
    public void test03TestLPRrangoC() {

        double[] saldosVector = {178.125, 78.125, -171.875, -171.875, -71.875, 328.125, -121.875, -46.875};

        HashMap<Integer, ArrayList<Transfer>> transfers = new HashMap<>();
        Balances balances = new Balances();

        for (int i = 0; i < saldosVector.length; i++) {
            balances.add(new Balance(i, saldosVector[i]));
            transfers.put(i, new ArrayList<>());
        }

        LPRangeSolver lpr = new LPRangeSolver(transfers, balances, 170);
        lpr.calcular();

        assertEquals(2, lpr.getValue());
    }
}
