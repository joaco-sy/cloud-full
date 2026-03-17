package ar.com.jconte.repartija.model.transferencesSolver.heuristica;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ar.com.jconte.repartija.model.manager.balance.Balance;
import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import java.util.List;

import org.junit.jupiter.api.Test;

public class HeuristicTest {

    @Test
    public void test00TestHeu() {
        double[] saldosVector = {178.125, 78.125, -171.875, -171.875, -71.875, 328.125, -121.875, -46.875};

        Balances balances = new Balances();
        for (int i = 0; i < saldosVector.length; i++) {
            balances.add(new Balance(i, saldosVector[i]));
        }

        Heuristic heu = new Heuristic(balances);
        List<Transfer> resultTransfers = heu.solve();

        assertEquals(7, resultTransfers.size(), "Cantidad de transferencias");

        double[][] expected = {
            {171.875, 2, 5},
            {171.875, 3, 0},
            {121.875, 6, 5},
            {71.875, 4, 1},
            {34.375, 7, 5},
            {6.25, 7, 1},
            {6.25, 7, 0}
        };
        for (int i = 0; i < expected.length; i++) {
            Transfer t = resultTransfers.get(i);
            assertEquals(expected[i][0], t.getAmount(), 0.001, "amount " + i);
            assertEquals((int)expected[i][1], t.getSender().getId(), "sender " + i);
            assertEquals((int)expected[i][2], t.getReceiver().getId(), "receiver " + i);
        }
    }
}
