package ar.com.jconte.repartija.model;

import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import java.util.ArrayList;
import java.util.Map;

public class Debugger {
    public static void showBalances(Balances actualBalances, String[] usersVector) {
        System.out.println("Balances:");
        for (int i = 0; i < actualBalances.size(); i++) {
            System.out.println(usersVector[i] + ": " + actualBalances.get(i).getAmount());
        }
        System.out.println();
    }

    public static void showTransfers(Map<Integer, ArrayList<Transfer>> transfers, String[] usersVector) {
        System.out.println("Transferencias:");
        for (Map.Entry<Integer, ArrayList<Transfer>> entry : transfers.entrySet()) {
            for (Transfer transfer : entry.getValue()) {
                System.out.println(usersVector[entry.getKey()] + " (" + Math.round(transfer.getAmount()) + ") " + "-> " + usersVector[transfer.getReceiver().getId()]);
            }
        }
        System.out.println();
    }

    public static void showAveragePaymentOfExpenses(ArrayList<Double> averagePaymentsOfExpenses, String[] expensesVector) {
        System.out.println("Promedio de gastos:");
        for (int i = 0; i < averagePaymentsOfExpenses.size(); i++) {
            System.out.println(expensesVector[i] + ": " + averagePaymentsOfExpenses.get(i));
        }
        System.out.println();
    }
}
