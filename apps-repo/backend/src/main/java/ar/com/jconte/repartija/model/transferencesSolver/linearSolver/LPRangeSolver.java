package ar.com.jconte.repartija.model.transferencesSolver.linearSolver;

import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import com.google.ortools.linearsolver.MPVariable;
import java.util.ArrayList;
import java.util.HashMap;

public class LPRangeSolver extends LPSolver {

    private Balances balances;

    private MPVariable[] saldoP;
    private MPVariable[] saldoN;
    private MPVariable[] YsaldoP;
    private double rango;

    public LPRangeSolver(HashMap<Integer, ArrayList<Transfer>> transfers, Balances balances, double rango) {
        super(transfers, balances);
        this.balances = balances;
        this.rango = rango;
    }

    public void calcular() {
        saldoP = new MPVariable[p];
        saldoN = new MPVariable[p];
        YsaldoP = new MPVariable[p];
        super.calcular();
    }

    @Override
    protected void varRestYFuncional() {

        String character;

        for (int i = 0; i < p; i++) {

            character = Character.toString((char) a_ASCII + i);
            declaracionSaldos(i, "S" + character);
            restriccionSaldos(i);
            restriccionesYSaldos(i);
            for (int j = 0; j < p; j++) {
                if (i != j) {
                    declaracionTransacciones(i, j, character);
                    restriccionYTransaccion(i, j);
                    funcional(i, j);
                }
            }
        }
    }

    private void declaracionSaldos(int i, String character) {

        saldoP[i] = solver.makeNumVar(0, M, "SP" + character);
        saldoN[i] = solver.makeNumVar(0, M, "SN" + character);
        YsaldoP[i] = solver.makeBoolVar("YSP" + character);
    }

    private void restriccionSaldos(int i) {

        // <= SPx - SNx <= Sx
        restriccion_a = solver.makeConstraint(balances.get(i).getAmount() - rango, balances.get(i).getAmount() + rango);
        restriccion_a.setCoefficient(saldoP[i], 1);
        restriccion_a.setCoefficient(saldoN[i], -1);
    }

    private void restriccionesYSaldos(int i) {

        // SP - MYsp <= 0
        // SN + MYsp <= M
        restriccion_a = solver.makeConstraint(-M, 0);
        restriccion_a.setCoefficient(saldoP[i], 1);
        restriccion_a.setCoefficient(YsaldoP[i], -M);
        restriccion_b = solver.makeConstraint(0, M);
        restriccion_b.setCoefficient(saldoN[i], 1);
        restriccion_b.setCoefficient(YsaldoP[i], M);
    }

    @Override
    protected void creacionRestriccionesDeTransacciones(int i) {

        // RA: Tab + Tac ... + Tax - SNa = 0
        // RB: Tba + Tca ... + Txa - SPa = 0
        restriccion_a = solver.makeConstraint(0, 0);
        restriccion_a.setCoefficient(saldoN[i], -1);
        restriccion_b = solver.makeConstraint(0, 0);
        restriccion_b.setCoefficient(saldoP[i], -1);
    }

    @Override
    protected void printSaldos(String character, int i) {
        if (saldoP[i].solutionValue() != 0)
            System.out.println("S" + character + " = " + saldoP[i].solutionValue());
        if (saldoN[i].solutionValue() != 0)
            System.out.println("S" + character + " = -" + saldoN[i].solutionValue());
    }
}
