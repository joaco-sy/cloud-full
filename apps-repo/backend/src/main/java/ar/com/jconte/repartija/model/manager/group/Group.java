package ar.com.jconte.repartija.model.manager.group;

import ar.com.jconte.repartija.model.BaseEntity;
import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.balance.Balance;
import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.group.payment.Payment;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import ar.com.jconte.repartija.model.transferencesSolver.heuristica.Heuristic;
import ar.com.jconte.repartija.utils.Rounder;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "GROUPS")
public class Group extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "GROUP_USERS", joinColumns = @JoinColumn(name = "group_id"), inverseJoinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"))
    private List<User> users;

    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private final List<Expense> expenses = new ArrayList<>();

    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Transfer> completedTransfers = new ArrayList<>();

    public Group() {
    }

    public Group(List<User> users) {
        this.users = users;
    }

    public List<Transfer> getCompletedTransfers() {
        for (Transfer t : completedTransfers) {
            t.setCompleted(true);
        }
        return completedTransfers;
    }

    public void setCompletedTransfers(List<Transfer> completedTransfers) {
        this.completedTransfers = completedTransfers;
    }

    public void addExpense(String expenseName, List<Payment> payments) {
        Expense expense = new Expense(expenseName, users);
        addExpense(expense, payments);
    }

    public void addExpense(String expenseName, List<User> debtors, List<Payment> payments) {
        Expense expense = new Expense(expenseName, debtors);
        addExpense(expense, payments);
    }

    private void addExpense(Expense expense, List<Payment> payments) {
        payments.forEach(expense::addPayment);
        expenses.add(expense);
    }

    public Balance getUserBalance(Integer userId) {
        double expenseBalance = expenses.stream().mapToDouble(expense -> expense.getPaymentBalanceByUserId(userId)).sum();
        double sentTransfers = completedTransfers.stream()
            .filter(t -> t.getSender().getId().equals(userId))
            .mapToDouble(Transfer::getAmount)
            .sum();
        double receivedTransfers = completedTransfers.stream()
            .filter(t -> t.getReceiver().getId().equals(userId))
            .mapToDouble(Transfer::getAmount)
            .sum();
        double total = expenseBalance + sentTransfers - receivedTransfers;
        total = Rounder.discardResidual(total);
        return new Balance(userId, total);
    }

    public double getAveragePaymentOfExpense(int expenseIndex) {
        return expenses.get(expenseIndex).getAveragePayment();
    }

    public Balances getUserBalances() {
        Balances balances = new Balances();
        if (users != null) {
            for (User user : users) {
                Balance balance = getUserBalance(user.getId());
                balances.add(balance);
            }
        }
        return balances;
    }

    public Integer getId() {
        return id;
    }

    public List<Expense> getExpenses() {
        return expenses;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public void removeUser(Integer userId) {
        users.removeIf(u -> u.getId().equals(userId));
        expenses.forEach(expense -> {
            expense.removeDebtor(userId);
            expense.removePaymentByCreditorId(userId);
        });
    }

    public List<Transfer> calculateTransfers() {
        Heuristic heuristic = new Heuristic(getUserBalances());
        return heuristic.solve();
    }

    public void removeTransfer(Integer transferId) {
        completedTransfers.removeIf(transfer -> transfer.getId().equals(transferId));
    }
}
