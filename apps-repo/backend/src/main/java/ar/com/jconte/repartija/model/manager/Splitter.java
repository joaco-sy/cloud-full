package ar.com.jconte.repartija.model.manager;

import ar.com.jconte.repartija.model.manager.balance.Balance;
import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.group.Expense;
import ar.com.jconte.repartija.model.manager.group.Group;
import ar.com.jconte.repartija.model.manager.group.payment.Payment;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import ar.com.jconte.repartija.model.manager.transfer.TransactionManager;

import java.util.ArrayList;
import java.util.List;

public class Splitter {

    private final List<User> users;
    private final Group group;
    private final TransactionManager TransactionManager;

    public Splitter() {
        users = new ArrayList<>();
        group = new Group(users);
        TransactionManager = new TransactionManager(users);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public List<Transfer> calculateHeuristic() {
        return TransactionManager.HeuristicSolver(this.getBalances());
    }

    public Balance getUserBalance() {
        return group.getUserBalance(0);
    }

    public void addExpense(String expenseName, List<Payment> payments) {
        group.addExpense(expenseName, payments);
    }

    public void addExpense(String expenseName, List<User> debtors, List<Payment> payments) {
        group.addExpense(expenseName, debtors, payments);
    }

    public Balances getBalances() {
        Balances balances = new Balances();
        for (User user : users) {
            balances.add(group.getUserBalance(user.getId()));
        }
        return balances;
    }

    public ArrayList<Double> getAveragePaymentsOfExpenses() {
        ArrayList<Double> averagePayments = new ArrayList<>();
        for (Expense expense : group.getExpenses()) {
            averagePayments.add(expense.getAveragePayment());
        }
        return averagePayments;
    }
}
