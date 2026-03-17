package ar.com.jconte.repartija.model.transferencesSolver.linearSolver;

import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;

import java.util.ArrayList;
import java.util.HashMap;

public class LPOriginalSolver extends LPSolver {

    private double[] saldoP;
    private double[] saldoN;

    public LPOriginalSolver(HashMap<Integer, ArrayList<Transfer>> transfers, Balances balances) {
        super(transfers, balances);

        saldoP = new double[p];
        saldoN = new double[p];

        for (int i = 0; i < p; i++) {
            if (balances.get(i).getAmount() < 0) {
                saldoN[i] = Math.abs(balances.get(i).getAmount());
                saldoP[i] = 0.0;
            } else {
                saldoP[i] = balances.get(i).getAmount();
                saldoN[i] = 0.0;
            }
        }
    }

    @Override
    protected void varRestYFuncional() {

        String character;

        for (int i = 0; i < p; i++) {
            character = Character.toString((char) a_ASCII + i);
            for (int j = 0; j < p; j++) {
                if (i != j) {
                    declaracionTransacciones(i, j, character);
                    restriccionYTransaccion(i, j);
                    funcional(i, j);
                }
            }
        }
    }

    @Override
    protected void creacionRestriccionesDeTransacciones(int i) {

        // RA: Tab + Tac ... + Tax = SNa
        // RB: Tba + Tca ... + Txa = SPa
        restriccion_a = solver.makeConstraint(saldoN[i], saldoN[i]);
        restriccion_b = solver.makeConstraint(saldoP[i], saldoP[i]);
    }

    @Override
    protected void printSaldos(String character, int i) {
        if (saldoP[i] != 0)
            System.out.println("S" + character + " = " + saldoP[i]);
        if (saldoN[i] != 0)
            System.out.println("S" + character + " = -" + saldoN[i]);
    }
}
