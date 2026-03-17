package ar.com.jconte.repartija.model.manager;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ar.com.jconte.repartija.model.manager.balance.Balances;
import ar.com.jconte.repartija.model.manager.group.payment.Payment;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import java.util.*;
import org.junit.jupiter.api.Test;

public class SplitterTest {

    public void assertTransfers(double[][][] expected, List<Transfer> actual) {
        int idx = 0;
        for (int i = 0; i < expected.length; i++) {
            for (int j = 0; j < expected[i].length; j++) {
                double expectedAmount = expected[i][j][0];
                int expectedReceiver = (int) expected[i][j][1];
                Transfer actualTransfer = actual.get(idx++);
                assertEquals(expectedAmount, actualTransfer.getAmount());
                assertEquals(expectedReceiver, actualTransfer.getReceiver().getId());
            }
        }
    }

    private void assertBalances(Double[] expectedBalances, Balances actualBalances) {
        for (int i = 0; i < expectedBalances.length; i++) {
            assertEquals(expectedBalances[i], actualBalances.get(i).getAmount());
        }
    }

    private void createExpense(double[] paymentsVector, Splitter splitter, List<Integer> debtorsIds, String expense_name) {
        List<Payment> payments = new ArrayList<>();
        List<User> debtors = new ArrayList<>();
        for (int i = 0; i < paymentsVector.length; i++) {
            User user = new User();
            user.setId(i);
            payments.add(new Payment(paymentsVector[i], user));
            if (debtorsIds.contains(i)) {
                debtors.add(user);
            }
        }
        splitter.addExpense(expense_name, debtors, payments);
    }

    @Test
    public void test00NoPaymentsUserBalance() {

        Splitter splitter = new Splitter();
        splitter.addUser(new User());

        assertEquals(0.0, splitter.getUserBalance());
    }

    @Test
    public void test01HeuristicWithOneExpense() {

        String[] usersVector = {"a", "b", "c", "d", "e"};
        Splitter splitter = new Splitter();

        for (String name : usersVector) {
            splitter.addUser(new User());
        }

        double[] paymentsVector = {100, 200, 300, 500, 1100};
        List<Payment> payments = new ArrayList<>();
        for (int i = 0; i < paymentsVector.length; i++) {
            User user = new User();
            user.setId(i);
            payments.add(new Payment(paymentsVector[i], user));
        }
        splitter.addExpense("Gasto 1", payments);

        List<Transfer> actualTransfers = splitter.calculateHeuristic();

        double[][][] expectedTransfers = {{{340.0, 4}}, {{240.0, 4}}, {{80.0, 4}, {60.0, 3}}};

        assertTransfers(expectedTransfers, actualTransfers);
    }

    @Test
    public void test02HeuristicWithMultipleExpenses() {

        String[] usersVector = {"a", "b", "c", "d", "e", "f", "g", "h"};
        Splitter splitter = new Splitter();

        for (String name : usersVector) {
            splitter.addUser(new User());
        }

        List<Integer> debtorsIds = Arrays.asList(0, 1, 2, 3, 4, 5);
        double[] paymentsVector = {100, 200, 300, 500, 1100, 500}; // 450
        createExpense(paymentsVector, splitter, debtorsIds, "Gasto 1");

        debtorsIds = Arrays.asList(0, 1, 2, 3, 4, 5, 6);
        paymentsVector = new double[]{500, 478, 627, 125, 100, 40, 200}; // 295.7142857
        createExpense(paymentsVector, splitter, debtorsIds, "Gasto 2");

        debtorsIds = Arrays.asList(0, 1, 2, 3, 4, 5, 6);
        paymentsVector = new double[]{40, 87, 98, 45, 12, 55, 11}; // 49.71428571
        createExpense(paymentsVector, splitter, debtorsIds, "Gasto 3");

        List<Transfer> actualTransfers = splitter.calculateHeuristic();
        Balances actualBalances = splitter.getBalances();

        double[][][] expectedTransfers = {{{155.42857142857144, 2}}, {{30.42857142857133, 2}}, {}, {{81.71428571428567, 4}, {43.71428571428578, 2}}, {}, {{200.42857142857144, 4}}, {{134.42857142857144, 4}}, {}};

        Double[] expectedBalances = {-155.42857142857144, -30.428571428571438, 229.57142857142856, -125.42857142857144, 416.57142857142856, -200.42857142857144, -134.42857142857144, 0.0};

        // Debugger.showBalances(actualBalances, usersVector);
        // Debugger.showTransfers(actualTransfers, usersVector);
        assertBalances(expectedBalances, actualBalances);
        assertTransfers(expectedTransfers, actualTransfers);
    }
}
