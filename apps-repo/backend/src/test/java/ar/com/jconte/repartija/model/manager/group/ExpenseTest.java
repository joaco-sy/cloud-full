package ar.com.jconte.repartija.model.manager.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.group.payment.Payment;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class ExpenseTest {

    @Test
    public void test00SinglePaymentExpenseAverage() {
        User user1 = new User();
        user1.setId(1);
        Expense expense = new Expense("expense", List.of(user1));
        expense.addPayment(new Payment(200, user1));
        assertEquals(200.0, expense.getAveragePayment());
    }

    @Test
    public void test01MultiplePaymentsExpenseAverage() {
        List<User> users = List.of(
                new User() {
                    {
                        setId(1);
                    }
                }, new User() {
                    {
                        setId(2);
                    }
                }, new User() {
                    {
                        setId(3);
                    }
                }, new User() {
                    {
                        setId(4);
                    }
                }, new User() {
                    {
                        setId(5);
                    }
                }
        );
        Expense expense = new Expense("expense", users);
        for (int i = 0; i < users.size(); i++) {
            expense.addPayment(new Payment(100 * (i + 1) + 100, users.get(i)));
        }
        assertEquals(400.0, expense.getAveragePayment());
    }


    @Test
    public void test02AveragePaymentDividesByDebtors() {
        User user1 = new User(); user1.setId(1);
        User user2 = new User(); user2.setId(2);
        User user3 = new User(); user3.setId(3);
        Expense expense = new Expense("expense", List.of(user1, user2, user3));
        expense.addPayment(new Payment(120, user1));
        expense.addPayment(new Payment(30, user2));
        expense.addPayment(new Payment(80, user3));
        assertEquals(230/3.0, expense.getAveragePayment());
        expense.setDebtors(List.of(user1, user2));
        assertEquals(230/2.0, expense.getAveragePayment());
    }

    @Test
    public void test03NoPaymentsExpenseAverage() {
        User user1 = new User();
        user1.setId(1);
        Expense expense = new Expense("expense", List.of(user1));
        assertEquals(0.0, expense.getAveragePayment());
    }

    @Test
    public void test04SinglePaymentBalance() {
        User user1 = new User();
        user1.setId(1);
        Expense expense = new Expense("expense", List.of(user1));
        expense.addPayment(new Payment(12303, user1));
        assertEquals(0.0, expense.getPaymentBalanceByUserId(1));
    }

    @Test
    public void test05NoParticipateUserBalance() {
        User user1 = new User();
        user1.setId(1);
        Expense expense = new Expense("expense", List.of(user1));
        expense.addPayment(new Payment(2421, user1));
        assertEquals(0.0, expense.getPaymentBalanceByUserId(2));
    }

    @Test
    public void test06MultiplePaymentsBalance() {
        List<User> users = List.of(
                new User() {
                    {
                        setId(1);
                    }
                }, new User() {
                    {
                        setId(2);
                    }
                }, new User() {
                    {
                        setId(3);
                    }
                }, new User() {
                    {
                        setId(4);
                    }
                }, new User() {
                    {
                        setId(5);
                    }
                }
        );
        Expense expense = new Expense("expense", users);
        for (int i = 0; i < users.size(); i++) {
            expense.addPayment(new Payment(100 * (i + 1) + 100, users.get(i)));
        }
        assertEquals(-200.0, expense.getPaymentBalanceByUserId(1));
        assertEquals(-100.0, expense.getPaymentBalanceByUserId(2));
        assertEquals(0.0, expense.getPaymentBalanceByUserId(3));
        assertEquals(100.0, expense.getPaymentBalanceByUserId(4));
        assertEquals(200.0, expense.getPaymentBalanceByUserId(5));
    }
    @Test
    public void test07IfNotDebtorPositiveBalanceIqualPayment() {
        User user1 = new User(); user1.setId(1);
        User user2 = new User(); user2.setId(2);
        User user3 = new User(); user3.setId(3);
        Expense expense = new Expense("expense", List.of(user1, user2, user3));
        expense.addPayment(new Payment(90, user1));
        expense.addPayment(new Payment(60, user2));
        expense.addPayment(new Payment(30, user3));
        expense.setDebtors(List.of(user1, user2));
        assertEquals(30.0, expense.getPaymentBalanceByUserId(3));
        double avg = (90 + 60 + 30) / 2.0;
        assertEquals(90 - avg, expense.getPaymentBalanceByUserId(1));
        assertEquals(60 - avg, expense.getPaymentBalanceByUserId(2));
    }

    @Test
    public void test08RemoveDebtor() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        Expense expense = new Expense("Gasto", new ArrayList<>(List.of(u1, u2, u3)));
        expense.removeDebtor(2);
        assertFalse(expense.getDebtors().stream().anyMatch(u -> u.getId().equals(2)));
        assertEquals(2, expense.getDebtors().size());
    }

    @Test
    public void test09RemovePaymentByCreditorId() {
        User u1 = new User(); u1.setId(1);
        User u2 = new User(); u2.setId(2);
        User u3 = new User(); u3.setId(3);
        Expense expense = new Expense("Gasto", new ArrayList<>(List.of(u1, u2, u3)));
        expense.addPayment(new Payment(100, u1));
        expense.addPayment(new Payment(200, u2));
        expense.addPayment(new Payment(300, u3));
        expense.removePaymentByCreditorId(2);
        assertFalse(expense.getPayments().stream().anyMatch(p -> p.getCreditor().getId().equals(2)));
        assertEquals(2, expense.getPayments().size());
    }

    @Test
    public void test10BalanceIsZeroWhenNoDebtors() {
        User user1 = new User(); user1.setId(1);
        User user2 = new User(); user2.setId(2);
        User user3 = new User(); user3.setId(3);
        Expense expense = new Expense("SinDeudores", new ArrayList<>());
        expense.addPayment(new Payment(100, user1));
        expense.addPayment(new Payment(200, user2));
        assertEquals(0.0, expense.getPaymentBalanceByUserId(1));
        assertEquals(0.0, expense.getPaymentBalanceByUserId(2));
        assertEquals(0.0, expense.getPaymentBalanceByUserId(3));
    }
}
