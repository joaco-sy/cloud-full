package ar.com.jconte.repartija.model.transferencesSolver.linearSolver;

import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import com.google.ortools.Loader;
import com.google.ortools.linearsolver.*;
import java.util.ArrayList;
import java.util.HashMap;

public abstract class LPSolver {

    protected HashMap<Integer, ArrayList<Transfer>> transfer;
    protected int p;

    protected MPVariable[][] transaccion;
    protected MPVariable[][] Ytransaccion;
    protected MPConstraint restriccion_a;
    protected MPConstraint restriccion_b;

    protected double M;
    protected final int a_ASCII = 97;
    protected MPSolver solver;
    protected MPObjective objective;

    protected long value;

    public LPSolver(HashMap<Integer, ArrayList<Transfer>> transfer, Balances balances) {
        this.transfer = transfer;
        this.p = balances.size();
        this.M = balances.getMax();
    }

    public void calcular() {

        Loader.loadNativeLibraries();
        solver = MPSolver.createSolver("SCIP");
        objective = solver.objective();
        transaccion = new MPVariable[p][p];
        Ytransaccion = new MPVariable[p][p];

        varRestYFuncional();
        restriccionesDeTransacciones();

        objective.setMinimization();
        solver.setTimeLimit(150000);
        solver.solve();

        value = Math.round(objective.value());
        PrintSolution();
    }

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

    protected void declaracionTransacciones(int i, int j, String character) {

        transaccion[i][j] = solver.makeNumVar(0, M, character);
        Ytransaccion[i][j] = solver.makeBoolVar("y" + character);
    }

    protected void restriccionYTransaccion(int i, int j) {

        // 0 <= Y*M -T <= INF
        double infinity = Double.POSITIVE_INFINITY;
        restriccion_a = solver.makeConstraint(0, infinity);
        restriccion_a.setCoefficient(Ytransaccion[i][j], M);
        restriccion_a.setCoefficient(transaccion[i][j], -1);
    }

    protected void funcional(int i, int j) {
        // Z = Yab + Yac ... + Yax
        objective.setCoefficient(Ytransaccion[i][j], 1);
    }

    protected void restriccionesDeTransacciones() {

        // RA: Tab + Tac ... + Tax - SNa = 0
        // RB: Tba + Tca ... + Txa - SPa = 0

        for (int i = 0; i < p; i++) {
            creacionRestriccionesDeTransacciones(i);
            for (int j = 0; j < p; j++) {
                if (i != j) {
                    restriccion_a.setCoefficient(transaccion[i][j], 1);
                    restriccion_b.setCoefficient(transaccion[j][i], 1);
                }
            }
        }
    }

    protected abstract void creacionRestriccionesDeTransacciones(int i);

    public void PrintSolution() {

        System.out.println("Number of variables = " + solver.numVariables());
        System.out.println("Number of constraints = " + solver.numConstraints());
        System.out.println("Solution:");

        String character;

        for (int i = 0; i < p; i++) {
            character = Character.toString((char) a_ASCII + i);
            printSaldos(character, i);
        }

        for (int i = 0; i < p; i++)
            for (int j = 0; j < p; j++) {
                if (transaccion[i][j] != null)
                    if (Ytransaccion[i][j].solutionValue() != 0) {
                        character = "T" + Character.toString((char) a_ASCII + i) + Character.toString((char) a_ASCII + j);
                        System.out.println(character + " = " + transaccion[i][j].solutionValue());
                        ar.com.jconte.repartija.model.manager.User sender = new ar.com.jconte.repartija.model.manager.User();
                        sender.setId(i);
                        ar.com.jconte.repartija.model.manager.User receiver = new ar.com.jconte.repartija.model.manager.User();
                        receiver.setId(j);
                        transfer.get(i).add(new Transfer(sender, receiver, round3D(transaccion[i][j].solutionValue())));
                    }
            }

        System.out.println("Lineal Model value: " + Math.round(objective.value()));
    }

    private double round3D(double x) {
        return Math.round(x * 1000.0) / 1000.0;
    }

    public long getValue() {
        return value;
    }

    protected abstract void printSaldos(String character, int i);
}
