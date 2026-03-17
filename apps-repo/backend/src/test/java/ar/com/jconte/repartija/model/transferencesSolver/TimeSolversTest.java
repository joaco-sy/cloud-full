package ar.com.jconte.repartija.model.transferencesSolver;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ar.com.jconte.repartija.model.manager.balance.Balance;
import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import ar.com.jconte.repartija.model.transferencesSolver.heuristica.Heuristic;
import ar.com.jconte.repartija.model.transferencesSolver.linearSolver.LPOriginalSolver;
import ar.com.jconte.repartija.model.transferencesSolver.linearSolver.LPRangeSolver;
import ar.com.jconte.repartija.model.transferencesSolver.linearSolver.LPRangeSolver2;
import java.util.ArrayList;
import java.util.HashMap;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class TimeSolversTest {

    private void fillBalancesAndtransfers(double[] paymentsvector, HashMap<Integer, ArrayList<Transfer>> transfers, Balances balances) {
        double total = 0;
        for (double payment : paymentsvector)
            total += payment;
        double avg = total / paymentsvector.length;
        for (int i = 0; i < paymentsvector.length; i++) {
            transfers.put(i, new ArrayList<>());
            balances.add(new Balance(i, paymentsvector[i] - avg));
        }
    }

    @Disabled("Test ignorado")
    @Test
    public void test00TestLPO() {
        double[] paymentsvector = {100, 50, 200, 80, 400, 300, 214, 123, 543, 123, 653, 0, 0, 123, 453, 100, 50, 200, 80, 400, 300, 214, 123, 543, 123, 653};
        HashMap<Integer, ArrayList<Transfer>> transfers = new HashMap<>();
        Balances balances = new Balances();
        fillBalancesAndtransfers(paymentsvector, transfers, balances);
        LPOriginalSolver lpo = new LPOriginalSolver(transfers, balances);
        lpo.calcular();
        assertEquals(7, lpo.getValue());
    }

    @Disabled("Test ignorado")
    @Test
    public void test01TestLPR() {
        double[] paymentsvector = {100, 50, 200, 80, 400, 300, 214, 123, 543, 123, 653, 0, 0, 123, 453, 100, 50, 200, 80, 400, 300, 214, 123, 543, 123, 653, 100, 50, 200, 123, 453, 100, 50, 50, 200};
        HashMap<Integer, ArrayList<Transfer>> transfers = new HashMap<>();
        Balances balances = new Balances();
        fillBalancesAndtransfers(paymentsvector, transfers, balances);
        LPRangeSolver lpr = new LPRangeSolver(transfers, balances, 0);
        lpr.calcular();
        assertEquals(13, lpr.getValue());
    }

    @Disabled("Test ignorado")
    @Test
    public void test03TestLPR2() {
        double[] paymentsvector = {100, 50, 200, 80, 400, 300, 214, 123, 543, 123, 653, 0, 0, 123, 453, 100, 50, 200, 80, 400, 300, 214, 123, 543, 123, 653};
        HashMap<Integer, ArrayList<Transfer>> transfers = new HashMap<>();
        Balances balances = new Balances();
        fillBalancesAndtransfers(paymentsvector, transfers, balances);
        LPRangeSolver2 lpr = new LPRangeSolver2(transfers, balances, 40);
        lpr.calcular();
        assertEquals(9, lpr.getValue());
    }

    @Disabled("Test ignorado")
    @Test
    public void test04TestHeuristic() {
        double[] paymentsvector = {100, 50, 200, 80, 400, 300, 214, 123, 543, 123, 653, 0, 0, 123, 453, 100, 50, 200, 80, 400, 300, 214, 123, 543, 123, 653};
        Balances balances = new Balances();
        double total = 0;
        for (double payment : paymentsvector)
            total += payment;
        double avg = total / paymentsvector.length;
        for (int i = 0; i < paymentsvector.length; i++) {
            balances.add(new Balance(i, paymentsvector[i] - avg));
        }
        Heuristic heu = new Heuristic(balances);
        java.util.List<Transfer> resultTransfers = heu.solve();
        assertEquals(13, resultTransfers.size());
    }
}
