package ar.com.jconte.repartija.model.manager.group;

import ar.com.jconte.repartija.model.BaseEntity;
import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.group.payment.Payment;
import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "EXPENSES")
public class Expense extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @OneToMany(mappedBy = "expense", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Payment> payments = new ArrayList<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "EXPENSE_DEBTORS", joinColumns = @JoinColumn(name = "expense_id"), inverseJoinColumns = @JoinColumn(name = "debtor_id", referencedColumnName = "id"))
    private List<User> debtors = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", referencedColumnName = "id")
    private Group group;

    public Expense() {
    }

    public Expense(String name, List<User> debtors) {
        this.name = name;
        this.debtors = debtors;
    }

    public Double getAmount() {
        return payments.stream().mapToDouble(Payment::getAmount).sum();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }

    public List<User> getDebtors() {
        return debtors;
    }

    public void setDebtors(List<User> debtors) {
        this.debtors = debtors;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public void addDebtor(User debtor) {
        if (!debtors.contains(debtor)) {
            debtors.add(debtor);
        }
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    public double getAveragePayment() {
        int numDebtors = debtors == null ? 0 : debtors.size();
        if (numDebtors == 0) return 0.0;
        double total = payments.stream().mapToDouble(Payment::getAmount).sum();
        return total / numDebtors;
    }

    public double getPaymentBalanceByUserId(Integer userId) {
        if (hasNoDebtors()) {
            return 0.0;
        }

        double paid = payments.stream()
            .filter(p -> Objects.equals(p.getCreditor().getId(), userId))
            .mapToDouble(Payment::getAmount)
            .findFirst()
            .orElse(0.0);
                
        if (!isDebtor(userId)) {
            return paid;
        }
        double avg = getAveragePayment();
        return paid - avg;
    }

    private boolean hasNoDebtors() {
        return debtors == null || debtors.isEmpty();
    }

    private boolean isDebtor(Integer userId) {
        return debtors.stream().anyMatch(u -> Objects.equals(u.getId(), userId));
    }

    public void removeDebtor(Integer userId) {
        debtors.removeIf(u -> u.getId().equals(userId));
    }

    public void removePaymentByCreditorId(Integer creditorId) {
        payments.removeIf(p -> p.getCreditor().getId().equals(creditorId));
    }
}
