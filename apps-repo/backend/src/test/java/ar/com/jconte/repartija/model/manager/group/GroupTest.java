package ar.com.jconte.repartija.model.manager.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.group.payment.Payment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;

public class GroupTest {

    @Test
    public void test00SaldoDeUsuariosConUnGasto() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        List<User> users = Arrays.asList(u1, u2, u3);
        Group group = new Group(users);
        List<Payment> payments = Arrays.asList(
                new Payment(200, users.get(0)), new Payment(100, users.get(1)), new Payment(30, users.get(2))
        );
        group.addExpense("G1", payments);
        assertEquals(110.0, group.getAveragePaymentOfExpense(0));
        assertEquals(90.0, group.getUserBalance(1).getAmount());
        assertEquals(-10.0, group.getUserBalance(2).getAmount());
        assertEquals(-80.0, group.getUserBalance(3).getAmount());
    }

    @Test
    public void test01SaldoDeUsuarioConUnGastoUsuariosDesordenados() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        List<User> users = Arrays.asList(u1, u2, u3);
        Group group = new Group(users);
        List<Payment> payments = Arrays.asList(
                new Payment(100, users.get(1)), new Payment(30, users.get(2)), new Payment(200, users.get(0))
        );
        group.addExpense("G1", payments);
        assertEquals(110.0, group.getAveragePaymentOfExpense(0));
        assertEquals(90.0, group.getUserBalance(1).getAmount());
        assertEquals(-10.0, group.getUserBalance(2).getAmount());
        assertEquals(-80.0, group.getUserBalance(3).getAmount());
    }

    @Test
    public void test03SaldoDeUsuarioSinParticipar() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        List<User> users = Arrays.asList(u1, u2, u3);
        Group group = new Group(users);
        List<User> debtors = Arrays.asList(users.get(0), users.get(1));
        List<Payment> payments = Arrays.asList(
                new Payment(200, users.get(0)), new Payment(100, users.get(1))
        );
        group.addExpense("G1", debtors, payments);
        assertEquals(150.0, group.getAveragePaymentOfExpense(0));
        assertEquals(50.0, group.getUserBalance(1).getAmount());
        assertEquals(-50.0, group.getUserBalance(2).getAmount());
        assertEquals(0.0, group.getUserBalance(3).getAmount());
    }

    @Test
    public void test04SaldoDeUsuariosYGastosConMultiplesGastos() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        List<User> users = Arrays.asList(u1, u2, u3);
        Group group = new Group(users);
        List<Payment> payments1 = Arrays.asList(
                new Payment(50, users.get(0)), new Payment(88, users.get(1)), new Payment(96, users.get(2))
        );
        group.addExpense("G1", payments1);
        List<User> debtors2 = Arrays.asList(users.get(0), users.get(1));
        List<Payment> payments2 = Arrays.asList(
                new Payment(40, users.get(0)), new Payment(60, users.get(1))
        );
        group.addExpense("G2", debtors2, payments2);
        List<User> debtors3 = Arrays.asList(users.get(0), users.get(1), users.get(2));
        List<Payment> payments3 = Arrays.asList(
                new Payment(0, users.get(0)), new Payment(60, users.get(1)), new Payment(30, users.get(2))
        );
        group.addExpense("G1", debtors3, payments3);
        assertEquals(78.0, group.getAveragePaymentOfExpense(0));
        assertEquals(50.0, group.getAveragePaymentOfExpense(1));
        assertEquals(30.0, group.getAveragePaymentOfExpense(2));
        assertEquals(-68.0, group.getUserBalance(1).getAmount());
        assertEquals(50.0, group.getUserBalance(2).getAmount());
        assertEquals(18.0, group.getUserBalance(3).getAmount());
    }

    @Test
    public void test05GetUserBalances() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        List<User> users = Arrays.asList(u1, u2, u3);
        Group group = new Group(users);
        List<Payment> payments = Arrays.asList(
                        new Payment(200, u1), new Payment(100, u2), new Payment(30, u3)
        );
        group.addExpense("G1", payments);
        var balances = group.getUserBalances();
        assertEquals(3, balances.size());
        assertEquals(90.0, balances.get(0).getAmount());
        assertEquals(-10.0, balances.get(1).getAmount());
        assertEquals(-80.0, balances.get(2).getAmount());
    }

    @Test
    public void test06RemoveUserRemovesUserFromGroup() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        List<User> users = Arrays.asList(u1, u2, u3);
        Group group = new Group(new ArrayList<>(users));
        List<Payment> payments = Arrays.asList(
                new Payment(200, u1), new Payment(100, u2), new Payment(30, u3)
        );
        group.addExpense("G1", payments);
        group.removeUser(2);
        assertEquals(2, group.getUsers().size());
        assertEquals(false, group.getUsers().stream().anyMatch(u -> u.getId().equals(2)));
    }

    @Test
    public void test07RemoveUserAlsoRemovesDebtorAndPayments() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        List<User> users = Arrays.asList(u1, u2, u3);
        Group group = new Group(new ArrayList<>(users));
        List<Payment> payments = Arrays.asList(
                new Payment(200, u1), new Payment(100, u2), new Payment(30, u3)
        );
        group.addExpense("G1", payments);
        group.removeUser(2);
        Expense expense = group.getExpenses().get(0);
        assertEquals(false, expense.getDebtors().stream().anyMatch(u -> u.getId().equals(2)));
        assertEquals(false, expense.getPayments().stream().anyMatch(p -> p.getCreditor().getId().equals(2)));
    }

    @Test
    public void test08RemoveUserAlsoRemovesDebtorAndPaymentsInAllExpenses() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        List<User> users = Arrays.asList(u1, u2, u3);
        Group group = new Group(new ArrayList<>(users));
        List<Payment> payments1 = Arrays.asList(
                new Payment(200, u1), new Payment(100, u2), new Payment(30, u3)
        );
        List<Payment> payments2 = Arrays.asList(
                new Payment(50, u1), new Payment(60, u2), new Payment(70, u3)
        );
        group.addExpense("G1", payments1);
        group.addExpense("G2", payments2);
        group.removeUser(2);
        for (Expense expense : group.getExpenses()) {
            assertEquals(false, expense.getDebtors().stream().anyMatch(u -> u.getId().equals(2)));
            assertEquals(false, expense.getPayments().stream().anyMatch(p -> p.getCreditor().getId().equals(2)));
        }
    }

    @Test
    public void test09UserBalanceWithCompletedTransfers() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        List<User> users = Arrays.asList(u1, u2, u3);
        Group group = new Group(users);
        List<Payment> payments = Arrays.asList(
                new Payment(150, u1), new Payment(0, u2), new Payment(0, u3)
        );
        group.addExpense("G1", payments);
        Transfer t1 = new Transfer(u2, u1, 50, group);
        List<Transfer> completedTransfers = new ArrayList<>();
        completedTransfers.add(t1);
        group.setCompletedTransfers(completedTransfers);
        assertEquals(50.0, group.getUserBalance(1).getAmount());
        assertEquals(0.0, group.getUserBalance(2).getAmount());
        assertEquals(-50.0, group.getUserBalance(3).getAmount());
    }

    @Test
    public void test10NoResiudalOnBalance() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        List<User> users = Arrays.asList(u1, u3, u2);
        Group group = new Group(users);
        List<Payment> payments = Arrays.asList(
                new Payment(323, u1), new Payment(0, u3), new Payment(0, u2)
        );
        group.addExpense("G1", payments);
        Transfer t1 = new Transfer(u2, u1, 107.666666666667, group);
        List<Transfer> completedTransfers = new ArrayList<>();
        completedTransfers.add(t1);
        group.setCompletedTransfers(completedTransfers);

        assertEquals(0.0, group.getUserBalance(2).getAmount());
    }

}
